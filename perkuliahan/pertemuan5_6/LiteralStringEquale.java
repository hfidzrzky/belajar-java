// slide 13
// membandingkan dua string

package pertemuan5_6;

public class LiteralStringEquale {
    int dnaCode;

    public boolean equals(LiteralStringEquale literalString_equale) {
        return this.dnaCode == literalString_equale.dnaCode;
    }

    public static void main(String[] args) {
        LiteralStringEquale literalString_equale1 = new LiteralStringEquale();
        literalString_equale1.dnaCode = 1111222233;
        LiteralStringEquale literalString_equale2 = new LiteralStringEquale();
        literalString_equale2.dnaCode = 1111222233;
        System.out.println(literalString_equale1.equals(literalString_equale2));
    }
}