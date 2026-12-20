# Odbojkaški klub

Konzolna aplikacija u Javi za vođenje ženskog odbojkaškog kluba: igračice po pozicijama, trener,
utakmice (setovi), statistika, ocene igračica i plate. Projekat iz predmeta Objektno orijentisano programiranje.

## OOP principi
- **Enkapsulacija**: privatni atributi, setteri sa validacijom
- **Nasleđivanje**: Odbojkasica -> Dizacica, Smecerka, Srednjakinja, Libero
- **Polimorfizam**: @Override metode pozivaju se preko tipa Odbojkasica
- **Apstrakcija**: apstraktna klasa Odbojkasica, interfejs Ocenjivo
- **Kolekcije**: ArrayList igračica i utakmica u klasi Klub

## Pokretanje
1. Importuj projekat u Eclipse ili napravi Java Project i kopiraj src/.
2. Pokreni Main.java (Run As > Java Application).
