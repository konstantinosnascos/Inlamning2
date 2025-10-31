README – Kandidathanteringsapplikation
Dessa frågor fick GPT-5 men vissa svar presenteras bredvid andra anonyma modeller utan att jag får veta vilken som är vilken så måste jag utvärdera vilket svar som är bäst. Andra modeller som jämförts med är Qwen3, Radiance
Projektöversikt
Detta projekt är skapat som en del av kursen Utveckling med grundläggande Java.
Syftet är att utveckla en kommandobaserad applikation för rekryterare som kan hantera, filtrera och visa kandidater utifrån olika kriterier. Programmet är utvecklat med fokus på SOLID-principerna, Stream API, loggning via SLF4J, samt testning med JUnit och Mockito.

AI-stöd (Prompt-engineering)
Under utvecklingen användes en språkmodell (LLM) som ett stöd för att planera, reflektera och kvalitetssäkra koden. AI:n användes på ett begränsat och riktat sätt för att uppfylla kraven på prompt-engineering utan att överlåta utvecklingen helt till modellen.

Sammanfattning av prompts och svar
Förståelse av uppgift:
En genomgång av skoluppgiften för att klargöra krav, mål och bedömningspunkter.

Klassdesign:
Modellen föreslog en tydlig paketstruktur med model, repository, service, filters, ui, util, samt ett eventuellt app-paket. Klasser placerades enligt SOLID-principerna.

Placering av Application:
Diskussion om att Application ska fungera som en bootstrapper, som sätter upp objekt och startar huvudflödet. Rekommenderad placering i app-paket.

Genomgång av InputHelper:
Tidigare kod analyserades. Förslag gavs om att förbättra felhantering och flytta klassen till util-paketet.

Utarbetning av meny i MenuHandler:
Anpassning till kandidatlogik och skapande av menyvalen:
Lägg till, ta bort, visa alla, filtrera på bransch, filtrera på erfarenhet, sortera efter förnamn, avsluta.
Konkreta metodnamn föreslogs för varje alternativ.

Kontroll av kravuppfyllelse:
Verifiering av att menyvalen täcker samtliga funktionella krav i uppgiften. Ingen del av uppgiften kräver egna exception-klasser.

Helhetskontroll av hela projektet:
En total genomgång av samtliga krav (G-nivå). Slutsatsen blev att alla krav är uppfyllda, inklusive loggning, tester, SOLID, Stream API och prompt-dokumentation. Smärre förbättringar föreslogs för VG-nivå.

Bedömning av AI-användning:
Klargjorde att LLM-stödet använts på rätt nivå: som hjälp för strukturering, reflektion och verifiering snarare än full kodgenerering. Användningen är tillräcklig för G och väl avvägd även för VG.

Sammanfattning
Projektet uppfyller samtliga krav för godkänt betyg:

Summering av AI-användning
Sammanställde LLM-prompts till readme.md för copy/paste

Dessa frågor ställde jag till Qwen3 och jämfördes med svar från o3 Llama 4 Maverick, Claude Opus 4.1, GPT 5 (Thinking)

Sammanställning av använda prompts
Hur ska jag strukturera Application- och Main-klassen med mitt tidigare projekt som mall?
→ För att skapa en konsekvent och återanvändbar startstruktur.

Jag får NullPointerException vid filtrering – vad kan vara fel?
→ Identifierade att filter()-metod returnerade null istället för tom lista.

Ska jag tillåta specialtecken i namn (t.ex. @kostas)? Ska jag validera namn?
→ Ledde till införande av namnvalidering med regex i CandidateValidator.

Vilka enhetstester borde göras med Mockito för CandidateService rekommendera minst 3.
→ Föreslog fyra korrekta JUnit-tester med mock-objekt.

Följer mitt projekt SOLID-principerna?
→ Hjälpte till att formulera tydliga förklaringar till varför SRP, OCP och DIP följs.

Varför godkänner min validator ogiltiga namn som @kostas? Hur fixar jag det?
→ Resulterade i förbättrad valideringslogik med matches() och regex.

Sammanställ prompts som använts i detta projektet

Dessa prompts har använts aktivt för att felsöka, förbättra kodstruktur och stärka testning – i linje med kravet på prompt-engineering.

Efter allt detta har hela projektet matats in utan tidigare prompts för att kolla om det möter alla ställda krav. 
Utan tidigare prompts för att minska Ai:ns bias.
då användes Claude Sonnet 4.5