public class ExplanationProvider {

    public static String getExplanation() {
        return """
RSA paaiškinimas

1. RSA yra viešojo rakto kriptosistema.
Viešasis raktas naudojamas šifravimui, o privatusis raktas – dešifravimui.

2. Teorinis veikimo principas:
- Šifravimas: y = x^e mod n
- Dešifravimas: x = y^d mod n

3. Raktų generavimo idėja:
- parenkami du pirminiai skaičiai p ir q
- apskaičiuojama n = p * q
- apskaičiuojama Φ(n) = (p - 1)(q - 1)
- parenkamas viešasis eksponentas e
- randamas privatus eksponentas d

4. Šioje programoje:
- RSA realizuojamas naudojant Java kriptografijos biblioteką
- vartotojas įveda tekstą
- tekstas užšifruojamas viešuoju raktu
- šifrotekstas dešifruojamas privačiuoju raktu
- šifrotekstą galima išsaugoti į .txt failą ir vėliau nuskaityti
""";
    }
}