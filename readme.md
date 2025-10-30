README – Kandidathanteringsapplikation
Huvudsakligen använt GPT-5 men vissa svar presenteras bredvid andra anonyma modeller utan att jag får veta vilken som är vilken så måste jag utvärdera vilket svar som är bäst. Andra modeller som jämförts med är Qwen3, Radiance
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