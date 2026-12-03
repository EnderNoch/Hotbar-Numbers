# Hotbar Numbers

A small Fabric mod for Minecraft 26.3 that puts the numbers 1 to 9 on the hotbar slots, so you
can see which key picks which slot. The number sits in the top left corner of the slot and is
drawn over the item, with a shadow like the item count, so it stays readable on any item (or,
if you prefer, behind it). It shows on the hotbar at the bottom of the screen and on the hotbar
row of every inventory: your own, chests, furnaces, anvils, villagers, horses and both creative
tabs.

*[Po polsku niżej.](#po-polsku)*

<p><img src="src/main/resources/assets/hotbar-numbers/icon.png" width="160" alt="Hotbar Numbers icon"></p>

![The hotbar with the numbers over the items](screenshots/hotbar.png)

![The creative inventory with the numbers on the hotbar row](screenshots/inventory.png)

Tested on a MacBook Air M5 with Minecraft 26.3 and Fabric Loader 0.19.5, November 2026; the
screenshots are taken in the game, with the
[Dark OreUI Recreation](https://modrinth.com/resourcepack/dark-oreui-recreation) and
[Monocraft Font](https://github.com/EnderNoch/Monocraft-Font) resource packs.

## Install

1. Have a Minecraft 26.3 profile with [Fabric Loader](https://fabricmc.net/use/) — in the
   Modrinth App or Prism Launcher, just pick Fabric when creating the profile.
2. Download the `.jar` from [Releases](https://github.com/EnderNoch/Hotbar-Numbers/releases)
   and put it in the profile's `mods` folder.
3. Start the game. The numbers are there right away; size and opacity can be changed in the
   settings (below).

## Settings

With [Mod Menu](https://modrinth.com/mod/modmenu) installed, open **Mods → Hotbar Numbers →
settings** (the button next to the mod). Two sliders and a button, like the game's own options:

![The settings screen with the Size and Opacity sliders](screenshots/settings.png)

- **Size** — 50% to 200% of the normal text size, in steps of 1%.
- **Opacity** — 0% to 100%; at 0% (Off) the numbers are hidden.
- **Numbers** — *Over Items* (the default) or *Behind Items*: the item then covers the number
  where they overlap, like a number printed on the slot.

![The hotbar with the numbers at 150%](screenshots/hotbar-150.png)

The settings are saved in `config/hotbar-numbers.json`, which can also be edited by hand without
Mod Menu.

## Good to know

- **The numbers use the game's font.** If a resource pack changes the font, the numbers change
  with it — with [Monocraft Font](https://github.com/EnderNoch/Monocraft-Font) they are in
  Monocraft; without such a pack they are in the normal Minecraft font.
- **It works with any resource pack.** The numbers are drawn by the mod, not baked into a texture,
  so they fit dark and light inventory packs alike and nothing has to be edited.
- **Fabric API is not needed.** The mod uses only Fabric Loader.
- **Client-side only.** Servers don't need it and don't notice it, so it works on any server.
- **A future Minecraft update won't crash the game because of it.** If Mojang changes the hotbar
  or the inventory screens, the mod simply stops drawing until it's updated.

## Building

Gradle and Fabric Loom need JDK 25:

```
./gradlew build
```

The mod ends up in `build/libs/`.

## License

MIT, see [LICENSE](LICENSE).

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.

---

## Po polsku

Mały mod Fabric do Minecrafta 26.3, który wypisuje cyfry od 1 do 9 na slotach paska szybkiego
dostępu, żeby było widać, który klawisz wybiera który slot. Cyfra stoi w lewym górnym rogu slotu
i jest rysowana nad przedmiotem, z cieniem jak liczba przedmiotów, więc widać ją na każdym
przedmiocie (albo, jeśli wolisz, za nim). Pokazuje się na pasku na dole ekranu i w rzędzie paska
w każdym oknie z ekwipunkiem: własnym, skrzyni, pieca, kowadła, wieśniaka, konia i w obu
zakładkach trybu kreatywnego.

<p><img src="src/main/resources/assets/hotbar-numbers/icon.png" width="160" alt="Ikona Hotbar Numbers"></p>

![Pasek z cyframi nad przedmiotami](screenshots/hotbar.png)

![Ekwipunek trybu kreatywnego z cyframi w rzędzie paska](screenshots/inventory.png)

Sprawdzony na MacBooku Air M5 z Minecraftem 26.3 i Fabric Loaderem 0.19.5, listopad 2026; zrzuty
są zrobione w grze, z paczkami zasobów
[Dark OreUI Recreation](https://modrinth.com/resourcepack/dark-oreui-recreation) i
[Monocraft Font](https://github.com/EnderNoch/Monocraft-Font).

### Instalacja

1. Przygotuj profil Minecraft 26.3 z [Fabric Loaderem](https://fabricmc.net/use/): w Modrinth App
   albo Prism Launcherze wystarczy wybrać Fabric przy tworzeniu profilu.
2. Pobierz plik `.jar` z [Releases](https://github.com/EnderNoch/Hotbar-Numbers/releases) i wrzuć
   go do folderu `mods` profilu.
3. Uruchom grę. Cyfry są od razu; rozmiar i krycie zmienia się w ustawieniach (niżej).

### Ustawienia

Z zainstalowanym [Mod Menu](https://modrinth.com/mod/modmenu) otwórz **Mody → Hotbar Numbers →
ustawienia** (przycisk obok moda). Dwa suwaki i przycisk, jak w opcjach samej gry:

![Ekran ustawień z suwakami Rozmiar i Krycie](screenshots/settings.png)

- **Rozmiar**: od 50% do 200% zwykłej wielkości tekstu, co 1%.
- **Krycie**: od 0% do 100%; przy 0% (Wył.) cyfry są schowane.
- **Cyfry**: *Nad przedmiotami* (domyślnie) albo *Za przedmiotami*: przedmiot zasłania wtedy
  cyfrę tam, gdzie na siebie nachodzą, jak numer nadrukowany na slocie.

![Pasek z cyframi w rozmiarze 150%](screenshots/hotbar-150.png)

Ustawienia zapisują się w `config/hotbar-numbers.json`, który można też zmieniać ręcznie, bez
Mod Menu.

### Dobrze wiedzieć

- **Cyfry są pisane czcionką gry.** Jeśli paczka zasobów zmienia czcionkę, cyfry zmieniają się
  razem z nią: z [Monocraft Font](https://github.com/EnderNoch/Monocraft-Font) są w Monocraft, a
  bez takiej paczki zwykłą czcionką Minecrafta.
- **Działa z każdą paczką zasobów.** Cyfry rysuje mod, nie są wklejone w teksturę, więc pasują do
  ciemnych i jasnych paczek ekwipunku i niczego nie trzeba przerabiać.
- **Fabric API nie jest potrzebne.** Mod używa tylko Fabric Loadera.
- **Tylko po stronie klienta.** Serwery go nie potrzebują i go nie zauważają, więc działa na
  każdym serwerze.
- **Przyszła aktualizacja Minecrafta nie wysypie przez niego gry.** Jeśli Mojang zmieni pasek albo
  okna ekwipunku, mod po prostu przestanie rysować, dopóki nie dostanie aktualizacji.

### Budowanie

Gradle i Fabric Loom potrzebują JDK 25:

```
./gradlew build
```

Mod ląduje w `build/libs/`.

### Licencja

MIT, zobacz [LICENSE](LICENSE).

To nie jest oficjalny produkt Minecraft. Nie jest zatwierdzony przez Mojang ani Microsoft ani z
nimi powiązany.
