# Mobiiliohjelmointi-natiiviteknologioilla-week5-weatherApp
## Mitä tehtiin
  - Tehtävässä luotiin sääsovellus, joka hakee openweather api:sta sää tietoa ja näyttää sen ruudulla.
### Mitä Retrofit tekee?
  - Retrofit on kirjastom, joka tekee HTTP-pyynnöistä teosta helppoa ja tyyppiturvallista.
  - Retrofit luo sovellukselle verkkorajapinnan verkkopalvelun sisällön perusteella, se hakee dataa ja reitittää sen erillisen muunnoskirjaston läpi, joka dekoodaa dataa ja palauttaa sen objekteihin.
### Miten JSON muutetaan dataluokiksi?
  - JSON muutetaaan converter-gson:nin avulla dataluokiksi, kun on Retrofit käytössä.
  - JSON saadaan automaattisesti muutettua, kunhan luokat ovat oikein määriteltyjä.
### Miten coroutines toimii tässä?
  - coroutines luodaan viewModelScope.launch{} ja sulkeutuu automaattisesti kun viewmodel tuhoutuu.
  - suspend fun getWeather(), funktio voidaan keskeyttää ja coroutine jatkaa kun retrofit vastaa verkkokutsuun
  - coroutine mahdollistaa verkkokutsun tekemisen ilman että UI jäätyy.
### Miten UI-tila toimii?
  - MutableStateFlow säilyttää UI-tilan viewmodelissa,joka sisältää yhden ajankohtaisen arvon ja päivittää UI:n automaattisesti kun arvo muuttuu
  - Kun ``_weatherState.value`` arvo muuttuu UI päivittyy
### Miten API-key on tallennettu?
  - API-key on tallennettu local.properties tiedostoon ja build.gradle:app moduulissa haetaan api avain, jotta sitä voidaan käyttää koodissa:
    ``val apiKey = properties.getProperty("API_KEY") ?: ""
    buildConfigField("String", "API_KEY", "\"$apiKey\"")``

  - koodissa määritetään apiavain jota voidaan käyttää: `` private val apikey=BuildConfig.API_KEY ``

#### APK löytyy releasesta
#### Youtube-demo: https://youtu.be/y-UZ_rlzpCs
