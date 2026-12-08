"""Render the two-week README checklist from completion commit subjects."""
from datetime import date, timedelta
from html import escape
import hashlib
import json
import math
import os
import tempfile
from pathlib import Path
import re
import subprocess
import sys

ROOT = Path(__file__).resolve().parents[1]
START = '<!-- study-roadmap:start -->'
END = '<!-- study-roadmap:end -->'
ART = 'roadmap/trail.svg'


def git(*args, data=None, env=None):
    return subprocess.run(['git', *args], cwd=ROOT, input=data, text=True,
                          env=env, check=True, stdout=subprocess.PIPE).stdout


def duration(seconds):
    return f'{seconds // 3600}h {seconds % 3600 // 60:02}m'


def connector(day, start, end, done, size):
    x, y = start
    end_x, end_y = end
    if y == end_y:
        direction = 1 if end_x > x else -1
        dots = [(x + direction * offset, y) for offset in range(34, 67, 8)]
    else:
        # Follow the semicircle clockwise from the top row to the bottom row.
        radius = (end_y - y) / 2
        angles = [0.68 + (math.pi - 1.36) * i / 12 for i in range(13)]
        dots = [(x + radius * math.sin(angle), y + radius * (1 - math.cos(angle)))
                for angle in angles]

    full, remainder = divmod(done * len(dots), size)
    gradient = f'progress-day-{day}'
    elements = []
    if remainder:
        forward = end_x >= x
        offset = f'{100 * remainder / size:.3f}%'
        elements.append(f'<defs><linearGradient id="{gradient}" x1="{int(not forward)}" x2="{int(forward)}">'
                        f'<stop offset="{offset}" stop-color="#a1e68b"/>'
                        f'<stop offset="{offset}" stop-color="#72918c"/></linearGradient></defs>')
    for i, (cx, cy) in enumerate(dots):
        color = '#a1e68b' if i < full else '#72918c'
        if i == full and remainder:
            color = f'url(#{gradient})'
        elements.append(f'<circle cx="{cx:.2f}" cy="{cy:.2f}" r="3" fill="{color}"/>')
    return elements


def trail(counts, active):
    # The second week runs right-to-left so day eight follows day seven.
    points = [(68 + 100 * (i if i < 7 else 13-i), 74 if i < 7 else 177)
              for i in range(14)]
    svg = ['<svg xmlns="http://www.w3.org/2000/svg" width="744" height="250" viewBox="0 0 744 250" role="img">',
           '<title>Fourteen-day Java learning trail</title>',
           '<rect width="744" height="250" rx="22" fill="#122f36"/>',
           '<g font-family="system-ui,sans-serif" font-weight="700">',
           '<text x="38" y="30" fill="#addec8">WEEK 1  →</text>',
           '<text x="38" y="238" fill="#addec8">←  WEEK 2</text>']
    for i, (start, end) in enumerate(zip(points, points[1:])):
        svg.extend(connector(i + 1, start, end, *counts[i]))
    for i, ((x,y),(done,size)) in enumerate(zip(points,counts)):
        color = '#a1e68b' if done == size else '#ffc96c' if i == active else '#d2e1dd'
        if i == active:
            svg.append(f'<circle cx="{x}" cy="{y}" r="30" fill="none" stroke="#ffc96c" stroke-width="2"/>')
        svg.extend([f'<circle cx="{x}" cy="{y+4}" r="23" fill="#091e23"/>',
                    f'<circle cx="{x}" cy="{y}" r="23" fill="{color}"/>',
                    f'<text x="{x}" y="{y+7}" text-anchor="middle" font-size="20" fill="#153337">{i+1}</text>',
                    f'<text x="{x}" y="{y+42}" text-anchor="middle" font-size="13" fill="#e0eee9">{done}/{size}</text>'])
    return '\n'.join(svg + ['</g></svg>',''])


def render(days, completed):
    counts = [(sum(p['subject'] in completed for p in day['items']), len(day['items'])) for day in days]
    active = next((i for i,(done,size) in enumerate(counts) if done < size), None)
    total = sum(done for done,_ in counts)
    svg = trail(counts, active)
    revision = hashlib.sha256(svg.encode()).hexdigest()[:12]
    lines = [START, '## Java in 14 days', '', f'![Two-week trail showing completed parts for each day]({ART}?v={revision})', '',
             f'**{total} / 550 parts complete** · December 4–17, 2026 · 108h 39m of course material', '']
    if active is not None:
        nxt = next(p for p in days[active]['items'] if p['subject'] not in completed)
        lines += [f'**Continue with Day {active+1}** · [{escape(nxt["subject"])}]({nxt["path"]}/note.md)', '']
    lines += ['Open a day for its checklist. Pause at each challenge, solve it before the walkthrough, and test an edge case. Bring your code and the daily practice question to chat for hints and review.', '']
    for i,day in enumerate(days):
        items = day['items']
        done,size = counts[i]
        state = '✅' if done == size else '⭐' if i == active else '○'
        when = (date(2026,12,4)+timedelta(days=i)).strftime('%b %d')
        seconds = sum(p['seconds'] for p in items)
        practice = 1200 * sum('challenge' in p['subject'].lower() or p['kind']=='exercise' for p in items)
        lines += ['<details>',f'<summary>{state} <b>Day {i+1} · {escape(day["focus"])}</b> · {when} · {done}/{size}</summary>', '',
                  f'**Course time** {duration(seconds)} · **Estimated study time** {duration(seconds+practice+4800)}–{duration(seconds+practice+7200)}', '',
                  f'**Practice with me** · {day["practice"]}', '']
        for p in items:
            marker = 'x' if p['subject'] in completed else ' '
            timing = f'{p["seconds"]//60}:{p["seconds"]%60:02}' if p['seconds'] else 'untimed'
            title = escape(p['subject']).replace('[','&#91;').replace(']','&#93;').replace('*','&#42;')
            lines.append(f'- [{marker}] [{title}]({p["path"]}/note.md) · {timing}')
        lines += ['', '</details>', '']
    return '\n'.join(lines+[END]), svg


def replace_block(readme, block):
    before, start, rest = readme.partition(START)
    _, end, after = rest.partition(END)
    if not start or not end:
        raise ValueError('README roadmap boundary missing')
    return before + block + after


def stage_file(name, content, env=None):
    blob = git('hash-object','-w','--stdin',data=content).strip()
    git('update-index','--add','--cacheinfo',f'100644,{blob},{name}',env=env)


def main():
    days = json.loads((ROOT/'roadmap/plan.json').read_text())
    catalog = {p['path']:p for p in json.loads((ROOT/'curriculum.json').read_text())['parts']}
    subjects = set()
    for day in days:
        for item in day['items']:
            p = catalog[item['path']]
            number = p['number']
            title = re.sub(r'^\d+\. ', f'{number:03} ', p['title'])
            item['subject'] = re.sub(r'^Coding Exercise \d+:', f'Coding Exercise {number:03}:', title)
            item['kind'] = p['kind']
            subjects.add(item['subject'])
    after = sys.argv[1:] == ['--after-commit']
    pending = sys.argv[2] if sys.argv[1:2] == ['--finishing'] else None
    if pending and pending not in subjects:
        return
    if after and git('log','-1','--format=%s').strip() not in subjects:
        return
    completed = set(git('log','--format=%s','HEAD').splitlines())
    if pending:
        completed.add(pending)
    block, svg = render(days,completed)
    readme = ROOT/'README.md'
    working = replace_block(readme.read_text(),block)
    if after:
        parent = git('rev-parse','HEAD').strip()
        old = git('show',f'{parent}:README.md')
        new = replace_block(old,block)
        if old == new and svg == git('show',f'{parent}:{ART}'):
            return
        # Manual commits have already landed. Build a separate roadmap-only
        # tree so the user's staged or unstaged work cannot enter this commit.
        indexed = replace_block(git('show',':README.md'),block)
        with tempfile.TemporaryDirectory() as tmp:
            env = dict(os.environ,GIT_INDEX_FILE=str(Path(tmp)/'index'))
            git('read-tree',parent,env=env)
            stage_file('README.md',new,env)
            stage_file(ART,svg,env)
            tree = git('write-tree',env=env).strip()
            commit = git('commit-tree',tree,'-p',parent,'-m','Update Java study trail').strip()
            git('update-ref','-m','Update Java study trail','HEAD',commit,parent)
        stage_file('README.md',indexed)
        stage_file(ART,svg)
    readme.write_text(working)
    (ROOT/ART).write_text(svg)


if __name__ == '__main__':
    main()
