package dev.lpa.sealed;

public sealed class SpecialAbstractClass permits FinalKid, NonSealedKid, SealedKid, SpecialAbstractClass.Kid, FreeGrandKid {

    final class Kid extends SpecialAbstractClass {

    }
}
