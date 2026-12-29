package com.example.data.model

/**
 * YouTube Shorts Content Types / Niches (56 Niches across 7 Core Categories)
 * Tuned for viral reach, retention hooks, pacing, and vocabulary.
 */
enum class ShortsContentType(
    val id: String,
    val displayName: String,
    val emoji: String,
    val description: String,
    val defaultPacing: String,
    val suggestedHook: String,
    val category: String = "General",
    val defaultTopic: String = "",
    val defaultHashtags: List<String> = emptyList()
) {
    // --- 1. Tech & Software (8 Niches) ---
    TECH_GADGETS(
        id = "tech_gadgets",
        displayName = "Tech & Gadgets Review",
        emoji = "📱",
        description = "Unboxings, hidden OS features, camera comparisons, gadget teardowns, and productivity hacks.",
        defaultPacing = "Snappy & fast-paced with UI screen zoom-ins",
        suggestedHook = "Stop scrolling if you own an iPhone or Android...",
        category = "Tech & Software",
        defaultTopic = "Secret iPhone & Android features nobody uses",
        defaultHashtags = listOf("#tech", "#technology", "#gadgets", "#techhacks", "#smartphone")
    ),
    CODING_DEV(
        id = "coding_dev",
        displayName = "Coding & Dev Hacks",
        emoji = "💻",
        description = "Quick software architecture tips, terminal one-liners, CSS tricks, clean code vs spaghetti code.",
        defaultPacing = "Rhythmic keyboard SFX, IDE screen splits, rapid highlight zooms",
        suggestedHook = "90% of developers are still writing this code wrong...",
        category = "Tech & Software",
        defaultTopic = "The 1 CSS property that replaces 50 lines of JavaScript",
        defaultHashtags = listOf("#coding", "#programming", "#developer", "#softwareengineer", "#webdev")
    ),
    AI_TOOLS(
        id = "ai_tools",
        displayName = "AI Tools & Automation",
        emoji = "🤖",
        description = "Breakthrough AI releases, LLM prompting secrets, multi-agent workflows, and productivity pipelines.",
        defaultPacing = "High velocity screen reveals, prompt comparisons, before/after splits",
        suggestedHook = "3 Free AI tools that feel completely illegal to use in 2026...",
        category = "Tech & Software",
        defaultTopic = "3 Free AI tools that feel illegal to use in 2026",
        defaultHashtags = listOf("#ai", "#aitools", "#chatgpt", "#artificialintelligence", "#futuretech")
    ),
    CYBERSECURITY(
        id = "cybersecurity",
        displayName = "Cybersecurity & Privacy",
        emoji = "🛡️",
        description = "Data breach warnings, ethical hacking demonstrations, password vault audits, phishing alerts.",
        defaultPacing = "Terminal matrix text, urgent alarm sound cues, red warning banners",
        suggestedHook = "If your phone receives this text message, do NOT open it...",
        category = "Tech & Software",
        defaultTopic = "How hackers can clone your SIM card in 30 seconds",
        defaultHashtags = listOf("#cybersecurity", "#hacking", "#infosec", "#privacy", "#techsafety")
    ),
    PC_BUILDING(
        id = "pc_building",
        displayName = "PC Battlestations & Hardware",
        emoji = "🖥️",
        description = "Custom GPU builds, cable management perfection, thermal paste mistakes, monitor desk setups.",
        defaultPacing = "Peeling plastic film ASMR, mechanical clicks, RGB cycle transitions",
        suggestedHook = "The $200 PC building mistake that ruins your motherboard instantly...",
        category = "Tech & Software",
        defaultTopic = "The biggest mistake first-time PC builders make with thermal paste",
        defaultHashtags = listOf("#pcbuild", "#gamingpc", "#custompc", "#hardware", "#gpu")
    ),
    SMART_HOME(
        id = "smart_home",
        displayName = "Smart Home & Automation",
        emoji = "🏠",
        description = "NFC tap shortcuts, automated lighting, robot vacuum routines, smart thermostat energy hacks.",
        defaultPacing = "Seamless light color shifts, phone tap POV, kinetic room walkthroughs",
        suggestedHook = "This $1 NFC tag turns on my entire morning routine...",
        category = "Tech & Software",
        defaultTopic = "Automate your entire morning routine with home assistant",
        defaultHashtags = listOf("#smarthome", "#homeautomation", "#iot", "#smartliving", "#techhome")
    ),
    APP_REVIEWS(
        id = "app_reviews",
        displayName = "Hidden Apps & Software",
        emoji = "📲",
        description = "Under-the-radar utility apps, open-source productivity gems, widget customizations.",
        defaultPacing = "Rapid UI swipe transitions, app icon spotlight pop-ups",
        suggestedHook = "The secret productivity app Silicon Valley founders use every day...",
        category = "Tech & Software",
        defaultTopic = "The secret productivity app Silicon Valley founders use",
        defaultHashtags = listOf("#apps", "#software", "#productivity", "#androidapps", "#iosapps")
    ),
    ROBOTICS_FUTURE(
        id = "robotics_future",
        displayName = "Robotics & Future Tech",
        emoji = "🦾",
        description = "Humanoid robot agility, brain-computer interfaces, cybernetics, autonomous drone swarms.",
        defaultPacing = "Sci-fi riser sweeps, mechanical servo sound effects, slow motion impacts",
        suggestedHook = "Humanoid robots just learned how to do something terrifying...",
        category = "Tech & Software",
        defaultTopic = "Humanoid robots just learned how to do backflips and fold laundry",
        defaultHashtags = listOf("#robotics", "#futuretech", "#bostonmechanics", "#aihardware", "#techtrends")
    ),

    // --- 2. Finance & Business (8 Niches) ---
    FINANCE_WEALTH(
        id = "finance_wealth",
        displayName = "Finance & Money Mindset",
        emoji = "💰",
        description = "Side hustle breakdowns, tax loopholes, compound interest math, investing rules of millionaires.",
        defaultPacing = "Punchy kinetic text, coin/cash SFX, high contrast graphs",
        suggestedHook = "If you have $1,000 in your bank account right now, listen closely...",
        category = "Finance & Business",
        defaultTopic = "How wealthy people legally pay 0% tax on real estate",
        defaultHashtags = listOf("#finance", "#money", "#sidehustle", "#investing", "#wealth")
    ),
    CRYPTO_WEB3(
        id = "crypto_web3",
        displayName = "Crypto & Blockchain Alpha",
        emoji = "🪙",
        description = "Bitcoin halving cycles, on-chain analytics, Layer-2 scaling, tokenomics and DeFi strategies.",
        defaultPacing = "Candlestick chart zooms, ticker ticker sound effects, red/green glow accents",
        suggestedHook = "The Bitcoin pattern that repeats every single 4 years...",
        category = "Finance & Business",
        defaultTopic = "The Bitcoin halving cycle pattern that repeats every 4 years",
        defaultHashtags = listOf("#crypto", "#bitcoin", "#ethereum", "#blockchain", "#web3")
    ),
    REAL_ESTATE(
        id = "real_estate",
        displayName = "Real Estate & House Hacking",
        emoji = "🏢",
        description = "FHA loans, duplex house hacking, BRRRR strategy, tenant screening, property cash flow.",
        defaultPacing = "Architectural push-ins, spreadsheet cash-flow reveals, property walkthroughs",
        suggestedHook = "How to buy your first rental property with almost zero down payment...",
        category = "Finance & Business",
        defaultTopic = "How to buy your first duplex with just 3.5% down payment",
        defaultHashtags = listOf("#realestate", "#househacking", "#property", "#landlord", "#investing")
    ),
    SIDE_HUSTLES(
        id = "side_hustles",
        displayName = "Side Hustles & Solopreneur",
        emoji = "📈",
        description = "Digital products, micro-SaaS, print on demand, newsletter monetization, zero-inventory businesses.",
        defaultPacing = "Stripe dashboard revenue screenshots, step-by-step whiteboard arrows",
        suggestedHook = "The high-margin digital product anyone can launch in 48 hours...",
        category = "Finance & Business",
        defaultTopic = "High-margin digital products you can sell with zero inventory",
        defaultHashtags = listOf("#sidehustle", "#makemoneyonline", "#solopreneur", "#passiveincome", "#entrepreneur")
    ),
    CAREER_INTERVIEW(
        id = "career_interview",
        displayName = "Job Interview & Resume Hacks",
        emoji = "👔",
        description = "HR psychology, salary negotiation scripts, ATS resume formatting, executive interview answers.",
        defaultPacing = "Corporate office B-roll, green checkmark vs red X, text quote callouts",
        suggestedHook = "The exact sentence to say when asked 'What is your biggest weakness?'...",
        category = "Finance & Business",
        defaultTopic = "The exact sentence to say when asked 'What is your biggest weakness?'",
        defaultHashtags = listOf("#career", "#interviewtips", "#resume", "#jobsearch", "#corporate")
    ),
    ECOMMERCE_DROPSHIP(
        id = "ecommerce_dropship",
        displayName = "E-Commerce & Amazon FBA",
        emoji = "📦",
        description = "Winning product research, TikTok Shop viral marketing, supplier negotiations, packaging unboxings.",
        defaultPacing = "Speed-run product unboxings, analytics dashboard zooms, factory B-roll",
        suggestedHook = "How to find winning viral products on TikTok Shop in 5 minutes...",
        category = "Finance & Business",
        defaultTopic = "How to find winning viral products on TikTok Shop in 5 minutes",
        defaultHashtags = listOf("#ecommerce", "#amazonfba", "#dropshipping", "#shopify", "#business")
    ),
    STOCK_MARKET(
        id = "stock_market",
        displayName = "Stock Trading & Technicals",
        emoji = "📊",
        description = "Option Greeks, support & resistance levels, Fed interest rate decisions, earnings whispers.",
        defaultPacing = "Rapid multi-timeframe chart flips, economic indicator overlays",
        suggestedHook = "Why 90% of day traders fail in the first 15 minutes of market open...",
        category = "Finance & Business",
        defaultTopic = "Why 90% of day traders fail at the opening bell",
        defaultHashtags = listOf("#stocks", "#trading", "#wallstreet", "#investing", "#daytrader")
    ),
    LUXURY_BUSINESS(
        id = "luxury_business",
        displayName = "Billionaire Lore & Case Studies",
        emoji = "👑",
        description = "How luxury dynasties were founded, corporate takeovers, ruthless founder decisions.",
        defaultPacing = "Monochrome vintage archival photos, orchestral strings, cinematic slow push",
        suggestedHook = "How Bernard Arnault secretly built the world's largest luxury monopoly...",
        category = "Finance & Business",
        defaultTopic = "How Bernard Arnault secretly built the LVMH luxury empire",
        defaultHashtags = listOf("#business", "#billionaire", "#casestudy", "#luxury", "#success")
    ),

    // --- 3. Education & Science (8 Niches) ---
    EDUCATION_SCIENCE(
        id = "education_science",
        displayName = "Mind-Blowing Science",
        emoji = "🔬",
        description = "Quantum paradoxes, cosmic trivia, brain biology, 'Did you know?' revelations that shatter intuition.",
        defaultPacing = "Cosmic ambient soundscapes, rapid macro reveals, curiosity hooks",
        suggestedHook = "Scientists just discovered something terrifying in deep space...",
        category = "Education & Science",
        defaultTopic = "Why time actually moves slower on the ground floor",
        defaultHashtags = listOf("#science", "#education", "#didyouknow", "#facts", "#physics")
    ),
    ASTRONOMY_SPACE(
        id = "astronomy_space",
        displayName = "Cosmos & Astronomy",
        emoji = "🌌",
        description = "Black hole physics, James Webb deep field images, Mars terraforming, exoplanet discoveries.",
        defaultPacing = "Ethereal space ambient, slow cosmic zooms, planetary scale comparisons",
        suggestedHook = "James Webb Telescope just photographed something that breaks all laws of physics...",
        category = "Education & Science",
        defaultTopic = "James Webb Telescope just photographed something that breaks physics",
        defaultHashtags = listOf("#space", "#astronomy", "#nasa", "#universe", "#cosmos")
    ),
    ANCIENT_HISTORY(
        id = "ancient_history",
        displayName = "Ancient Civilizations & War",
        emoji = "⚔️",
        description = "Roman legion tactics, Egyptian tomb engineering, lost weapons, Spartan training regimes.",
        defaultPacing = "Heavy drum cadence, metallic sword draws, parchment map animations",
        suggestedHook = "The Greek Fire naval weapon recipe that history permanently lost...",
        category = "Education & Science",
        defaultTopic = "The Greek Fire naval weapon recipe that history permanently lost",
        defaultHashtags = listOf("#history", "#ancienthistory", "#rome", "#warfare", "#archaeology")
    ),
    PSYCHOLOGY_FACTS(
        id = "psychology_facts",
        displayName = "Dark Psychology & Mind Tricks",
        emoji = "🧠",
        description = "Body language tells, subconscious persuasion, cognitive biases, micro-expressions.",
        defaultPacing = "Intense eye contact macro, heartbeat audio riser, psychological spotlight",
        suggestedHook = "The psychological trick to make anyone tell the truth instantly...",
        category = "Education & Science",
        defaultTopic = "The psychological trick to make anyone tell the truth instantly",
        defaultHashtags = listOf("#psychology", "#mindtricks", "#humanbehavior", "#bodylanguage", "#mentalmodel")
    ),
    ANIMAL_WILDLIFE(
        id = "animal_wildlife",
        displayName = "Wild Animal Feats & Biology",
        emoji = "🦁",
        description = "Predator adaptations, apex hunting tactics, venom chemistry, extreme deep-sea creatures.",
        defaultPacing = "Sudden animal strike slow-mo, nature audio foley, high contrast biology facts",
        suggestedHook = "Why honey badgers are biologically immune to lethal cobra venom...",
        category = "Education & Science",
        defaultTopic = "Why honey badgers are immune to lethal cobra venom",
        defaultHashtags = listOf("#animals", "#wildlife", "#nature", "#biology", "#animalfacts")
    ),
    GEOGRAPHY_MAPS(
        id = "geography_maps",
        displayName = "Geopolitics & 3D Maps",
        emoji = "🗺️",
        description = "Enclaves, canal chokepoints, bizarre border disputes, population density 3D visualizations.",
        defaultPacing = "3D satellite globe rotations, colored border highlights, geopolitical pins",
        suggestedHook = "Why 95% of Egypt's population lives on only 3% of its land...",
        category = "Education & Science",
        defaultTopic = "Why 95% of Egypt's population lives on only 3% of its land",
        defaultHashtags = listOf("#geography", "#geopolitics", "#maps", "#countries", "#worldfacts")
    ),
    WEIRD_TRIVIA(
        id = "weird_trivia",
        displayName = "Bizarre Unbelievable Facts",
        emoji = "🤯",
        description = "Counter-intuitive facts, strange historical laws, animal anomalies, scientific coincidences.",
        defaultPacing = "Rapid punch-line reveals, meme sound cues, rapid text flashcards",
        suggestedHook = "Bananas are actually radioactive and botanically classified as berries...",
        category = "Education & Science",
        defaultTopic = "Bananas are actually radioactive and botanically classified as berries",
        defaultHashtags = listOf("#trivia", "#mindblown", "#funfacts", "#didyouknow", "#randomfacts")
    ),
    PHILOSOPHY_IDEAS(
        id = "philosophy_ideas",
        displayName = "Philosophy & Mind Paradoxes",
        emoji = "📜",
        description = "Stoic discipline, Nietzschean thought experiments, Ship of Theseus, simulation hypothesis.",
        defaultPacing = "Low cello resonance, dramatic typographic slides, meditative pacing",
        suggestedHook = "The Ship of Theseus paradox explained in 45 seconds...",
        category = "Education & Science",
        defaultTopic = "The Ship of Theseus paradox explained in 45 seconds",
        defaultHashtags = listOf("#philosophy", "#stoicism", "#deepthoughts", "#paradox", "#wisdom")
    ),

    // --- 4. Story & Mystery (7 Niches) ---
    STORYTELLING_CRIME(
        id = "storytelling_crime",
        displayName = "True Crime & Dark Lore",
        emoji = "🕵️",
        description = "Unsolved mysteries, psychological anomalies, chilling historical events, and bizarre revelations.",
        defaultPacing = "Suspenseful, dramatic pauses, deep bass drops, slow zooms",
        suggestedHook = "In 2014, three tourists went missing under impossible conditions...",
        category = "Story & Mystery",
        defaultTopic = "The bizarre 1971 mystery of D.B. Cooper's disappearance",
        defaultHashtags = listOf("#truecrime", "#mystery", "#storytime", "#history", "#creepy")
    ),
    URBAN_LEGENDS(
        id = "urban_legends",
        displayName = "Urban Legends & Paranormal",
        emoji = "👻",
        description = "Eerie folklore, backrooms lore, cursed artifacts, cryptids, unexplainable sightings.",
        defaultPacing = "Night vision grain filter, static glitch audio, low rumble bass",
        suggestedHook = "The skinwalker ranch sightings government investigators cannot explain...",
        category = "Story & Mystery",
        defaultTopic = "The skinwalker ranch sightings government investigators cannot explain",
        defaultHashtags = listOf("#paranormal", "#urbanlegend", "#creepy", "#scarystories", "#unexplained")
    ),
    DISASTER_SURVIVAL(
        id = "disaster_survival",
        displayName = "Disaster Survival Stories",
        emoji = "🌋",
        description = "Miracle rescues, mountaineering catastrophes, shipwreck survivals, solitary wilderness endurance.",
        defaultPacing = "Heartbeat monitor sound, intense weather B-roll, ticking countdown timer",
        suggestedHook = "She fell 10,000 feet from an exploding plane into the Amazon and survived...",
        category = "Story & Mystery",
        defaultTopic = "How Juliane Koepcke survived falling 10,000 feet from a plane into the Amazon",
        defaultHashtags = listOf("#survival", "#truestory", "#miracle", "#disaster", "#survivor")
    ),
    CONSPIRACY_DEBUNK(
        id = "conspiracy_debunk",
        displayName = "Declassified Government Files",
        emoji = "📁",
        description = "Project MKUltra, Area 51 flight records, Cold War spy operations, redacted FOIA documents.",
        defaultPacing = "Typewriter sound, black marker redaction peel, top-secret stamp animations",
        suggestedHook = "Project Stargate: The CIA psychic spying experiments confirmed in declassified files...",
        category = "Story & Mystery",
        defaultTopic = "Project Stargate: The CIA psychic spying experiments confirmed in declassified files",
        defaultHashtags = listOf("#declassified", "#secrets", "#ciadocs", "#historymystery", "#conspiracy")
    ),
    REDDIT_STORIES(
        id = "reddit_stories",
        displayName = "Viral Confessions & AITA",
        emoji = "🗣️",
        description = "AITA moral dilemmas, revenge stories, dramatic relationship reveals, workplace whistleblower drama.",
        defaultPacing = "Satisfying kinetic video (Minecraft parkour/kinetic sand) with bold word-by-word captions",
        suggestedHook = "My husband said he was working late, then his Apple Watch heart rate spiked...",
        category = "Story & Mystery",
        defaultTopic = "My husband said he was working late, then his Apple Watch heart rate spiked",
        defaultHashtags = listOf("#redditstories", "#aita", "#confession", "#relationship", "#storytime")
    ),
    MYTHOLOGY_FOLKLORE(
        id = "mythology_folklore",
        displayName = "Mythology & God Battles",
        emoji = "⚡",
        description = "Norse Ragnarok, Greek Olympian feuds, Egyptian underworld trials, Japanese Yokai.",
        defaultPacing = "Thunderclap impacts, epic choral crescendo, stylized illustrated character portraits",
        suggestedHook = "Why Thor once dressed up as a bride to steal back Mjolnir...",
        category = "Story & Mystery",
        defaultTopic = "Why Thor once dressed up as a bride to steal back Mjolnir",
        defaultHashtags = listOf("#mythology", "#norsemythology", "#greekmythology", "#gods", "#legends")
    ),
    COURTROOM_DRAMA(
        id = "courtroom_drama",
        displayName = "Courtroom Twists & Legal Battles",
        emoji = "⚖️",
        description = "Shocking cross-examinations, sovereign citizen fails, surprise evidence reveals, judge clapbacks.",
        defaultPacing = "Gavel smack SFX, split courtroom reaction shots, audio transcript highlights",
        suggestedHook = "The shocking moment a surprise witness walked in during a murder trial...",
        category = "Story & Mystery",
        defaultTopic = "The shocking moment a surprise witness walked in during a murder trial",
        defaultHashtags = listOf("#courtroom", "#lawyer", "#legal", "#trial", "#justice")
    ),

    // --- 5. Health, Fitness & Sports (7 Niches) ---
    FITNESS_NUTRITION(
        id = "fitness_nutrition",
        displayName = "Fitness & Hypertrophy Form",
        emoji = "💪",
        description = "Fix your squat/bench, 3-minute high protein meal prep, common gym mistakes, hypertrophy hacks.",
        defaultPacing = "Aggressive Phonk beat, form angle comparisons, red 'X' vs green checkmark",
        suggestedHook = "Never do this exercise if you want to grow your shoulders...",
        category = "Health & Sports",
        defaultTopic = "The single biggest deadlift mistake destroying your lower back",
        defaultHashtags = listOf("#fitness", "#gym", "#workout", "#gymtok", "#nutrition")
    ),
    CALISTHENICS(
        id = "calisthenics",
        displayName = "Calisthenics & Bodyweight Feats",
        emoji = "🤸",
        description = "Planched push-ups, muscle-up progressions, handstand balance, core tension mastery.",
        defaultPacing = "Outdoor bar workout beats, slow-motion extension holds, joint alignment arrows",
        suggestedHook = "The 3 progressive steps to achieve your first clean muscle-up...",
        category = "Health & Sports",
        defaultTopic = "The 3 progressive steps to achieve your first clean muscle-up",
        defaultHashtags = listOf("#calisthenics", "#bodyweight", "#muscleup", "#streetworkout", "#gymnastics")
    ),
    RUNNING_CARDIO(
        id = "running_cardio",
        displayName = "Running & Endurance Training",
        emoji = "🏃",
        description = "Cadence pacing, avoiding shin splints, marathon hydration, running shoe rotation advice.",
        defaultPacing = "Rhythmic footstep cadence, GPS watch overlay, heart rate zone graphics",
        suggestedHook = "How to run 5 miles without getting shin splints or side stitches...",
        category = "Health & Sports",
        defaultTopic = "How to run 5 miles without getting shin splints or side stitches",
        defaultHashtags = listOf("#running", "#marathon", "#jogging", "#cardio", "#endurance")
    ),
    BIOHACKING_LONGEVITY(
        id = "biohacking_longevity",
        displayName = "Sleep & Biohacking Science",
        emoji = "🧬",
        description = "Circadian light exposure, cold plunge protocols, fasting windows, magnesium glycinate benefits.",
        defaultPacing = "Clean clinical graphics, laboratory data overlays, crisp ambient pads",
        suggestedHook = "The military 2-minute sleep method that knocks you out cold...",
        category = "Health & Sports",
        defaultTopic = "The military 2-minute sleep method that knocks you out cold",
        defaultHashtags = listOf("#biohacking", "#sleephacks", "#longevity", "#huberman", "#healthoptimization")
    ),
    MARTIAL_ARTS_MMA(
        id = "martial_arts_mma",
        displayName = "Combat Sports & Boxing IQ",
        emoji = "🥊",
        description = "Knockout breakdowns, footwork angles, submission counters, UFC fight IQ dissection.",
        defaultPacing = "Impact punch sound FX, frame-by-frame strike trajectory arrows, octagon crowd noise",
        suggestedHook = "Why Mike Tyson's peek-a-boo stance made him impossible to hit...",
        category = "Health & Sports",
        defaultTopic = "Why Mike Tyson's peek-a-boo stance made him impossible to hit",
        defaultHashtags = listOf("#mma", "#ufc", "#boxing", "#martialarts", "#fightbreakdown")
    ),
    BASKETBALL_NBA(
        id = "basketball_nba",
        displayName = "Basketball Highlights & IQ",
        emoji = "🏀",
        description = "Ankle-breaker moves, shooting arc mechanics, clutch buzzer beaters, NBA defense rules.",
        defaultPacing = "Sneaker squeak on hardwood, swish sound effect, trajectory path arcs",
        suggestedHook = "The physics secret behind Steph Curry's 50-degree arc release...",
        category = "Health & Sports",
        defaultTopic = "The physics secret behind Steph Curry's 50-degree arc release",
        defaultHashtags = listOf("#basketball", "#nba", "#hoops", "#curry", "#bballiq")
    ),
    SOCCER_FOOTBALL(
        id = "soccer_football",
        displayName = "Soccer Tactics & Legendary Plays",
        emoji = "⚽",
        description = "Free kick knuckleball physics, tactical formations, tiki-taka passing triangles, VAR drama.",
        defaultPacing = "Stadium chant risers, goal net ripple sound, tactical chalkboard diagrams",
        suggestedHook = "How Pep Guardiola's inverted fullback revolutionized modern football...",
        category = "Health & Sports",
        defaultTopic = "How Pep Guardiola's inverted fullback revolutionized modern football",
        defaultHashtags = listOf("#soccer", "#football", "#messi", "#ronaldo", "#tactics")
    ),

    // --- 6. Creative, Arts & Pop Culture (8 Niches) ---
    COMEDY_SKITS(
        id = "comedy_skits",
        displayName = "Comedy & Relatable Skits",
        emoji = "😂",
        description = "Everyday ironies, retail worker POVs, corporate jargon satire, student struggles.",
        defaultPacing = "Fast conversational jump-cuts, sudden zoom-in on face reactions",
        suggestedHook = "Me pretending to listen in a 9 AM corporate meeting...",
        category = "Creative & Pop",
        defaultTopic = "When your boss says 'Quick 5 minute sync' at 4:55 PM on Friday",
        defaultHashtags = listOf("#comedy", "#funny", "#relatable", "#skit", "#humor")
    ),
    GAMING_MOMENTS(
        id = "gaming_moments",
        displayName = "Gaming Glitches & Clutch Plays",
        emoji = "🎮",
        description = "Impossible clutch plays, secret map locations, speedrun exploits, weapon tier lists.",
        defaultPacing = "60fps gameplay clips, meme SFX audio, loud victory/fail reactions",
        suggestedHook = "This hidden setting in GTA 6 changes everything...",
        category = "Creative & Pop",
        defaultTopic = "The secret easter egg developers hid for 10 years",
        defaultHashtags = listOf("#gaming", "#gamer", "#gameplay", "#twitch", "#clutch")
    ),
    MOVIE_BREAKDOWNS(
        id = "movie_breakdowns",
        displayName = "Cinema Details & Easter Eggs",
        emoji = "🍿",
        description = "Subtle background details in Christopher Nolan films, color theory in Pixar, deleted scenes.",
        defaultPacing = "Film projector clatter, freeze-frame red circles, cinematic contrast cuts",
        suggestedHook = "The subtle background clock detail in Oppenheimer nobody caught...",
        category = "Creative & Pop",
        defaultTopic = "The subtle background clock detail in Oppenheimer nobody caught",
        defaultHashtags = listOf("#movies", "#cinema", "#eastereggs", "#filmtok", "#moviedetails")
    ),
    MUSIC_PRODUCTION(
        id = "music_production",
        displayName = "Beatmaking & Music Production",
        emoji = "🎧",
        description = "808 sub-bass tuning, vocal chain compression, chord progression theory, sample flipping.",
        defaultPacing = "DAW screen recording, drum fill build-ups, sudden drop drops",
        suggestedHook = "The sidechain compression trick that makes your 808 hit through phone speakers...",
        category = "Creative & Pop",
        defaultTopic = "The sidechain compression trick that makes your 808 hit through phone speakers",
        defaultHashtags = listOf("#musicproducer", "#beatmaker", "#flstudio", "#producer", "#audioengineering")
    ),
    DIGITAL_ART(
        id = "digital_art",
        displayName = "Digital Art & Speedpaint",
        emoji = "🎨",
        description = "Procreate layer blending modes, lighting color bounce, brush textures, anatomy guidelines.",
        defaultPacing = "High-speed timelapse brushstrokes, satisfying layer reveal snap",
        suggestedHook = "The brush blend mode that gives digital art that traditional oil painting look...",
        category = "Creative & Pop",
        defaultTopic = "The brush blend mode that gives digital art that traditional oil painting look",
        defaultHashtags = listOf("#digitalart", "#speedpaint", "#procreate", "#artist", "#drawing")
    ),
    MAGIC_ILLUSIONS(
        id = "magic_illusions",
        displayName = "Magic Tricks & Street Illusions",
        emoji = "🪄",
        description = "Sleight of hand coin vanishes, card palming, mentalism cues, optical illusion secrets.",
        defaultPacing = "Slow-motion reveal, POV hand perspective, dramatic pause before disappearance",
        suggestedHook = "The classic disappearing coin trick exposed from the magician's perspective...",
        category = "Creative & Pop",
        defaultTopic = "The classic disappearing coin trick exposed from the magician's perspective",
        defaultHashtags = listOf("#magic", "#illusion", "#magician", "#sleightofhand", "#streetmagic")
    ),
    ANIME_MANGA(
        id = "anime_manga",
        displayName = "Anime Theories & Power Scaling",
        emoji = "⚔️",
        description = "Foreshadowing in One Piece/JJK, power tier debates, manga chapter breakdowns, creator trivia.",
        defaultPacing = "High-energy anime battle OST, manga panel zooms, bold impact fonts",
        suggestedHook = "The hidden foreshadowing in One Piece Chapter 1 that Oda planned 25 years ago...",
        category = "Creative & Pop",
        defaultTopic = "The hidden foreshadowing in One Piece Chapter 1 that Oda planned 25 years ago",
        defaultHashtags = listOf("#anime", "#manga", "#onepiece", "#jujutsukaisen", "#animetheory")
    ),
    LEGO_MINIATURES(
        id = "lego_miniatures",
        displayName = "Lego Builds & Diorama Art",
        emoji = "🧱",
        description = "Master builder illegal techniques, miniature resin water dioramas, stop-motion brick films.",
        defaultPacing = "Satisfying brick click ASMR, turntable 360-degree rotation, macro tilt-shift",
        suggestedHook = "The illegal Lego building techniques masters use to build curved roofs...",
        category = "Creative & Pop",
        defaultTopic = "The illegal Lego building techniques masters use to build curved roofs",
        defaultHashtags = listOf("#lego", "#legomoc", "#diorama", "#miniatures", "#afol")
    ),

    // --- 7. Lifestyle, Food, DIY & Practical (10 Niches) ---
    MOTIVATION_MINDSET(
        id = "motivation_mindset",
        displayName = "Motivation & Stoic Discipline",
        emoji = "⚡",
        description = "Dopamine detox rules, ruthless morning routines, mental toughness, stoic philosopher quotes.",
        defaultPacing = "Low cinematic cello, slow monochrome B-roll, bold serif subtitles",
        suggestedHook = "You're not lazy. You're just drowning in cheap dopamine...",
        category = "Lifestyle & DIY",
        defaultTopic = "How to permanently destroy brain fog in 48 hours",
        defaultHashtags = listOf("#motivation", "#mindset", "#discipline", "#stoic", "#growth")
    ),
    FACELESS_AI(
        id = "faceless_ai",
        displayName = "Faceless Automated Shorts",
        emoji = "👾",
        description = "Viral Reddit confessionals over Minecraft parkour/Subway Surfers, AI voiceover narratives.",
        defaultPacing = "Continuous hypnotic background video with bold word-by-word subtitles",
        suggestedHook = "Am I the jerk for cutting off my best friend after this wedding incident?",
        category = "Lifestyle & DIY",
        defaultTopic = "How faceless YouTube channels make $5,000/month with automated AI scripts",
        defaultHashtags = listOf("#facelesschannel", "#automation", "#youtubegrowth", "#aivideo", "#passiveincome")
    ),
    LIFESTYLE_TRAVEL(
        id = "lifestyle_travel",
        displayName = "Travel & Aesthetic Vlog",
        emoji = "✈️",
        description = "48 hours in Tokyo, budget luxury hacks, hidden alley cafes, aesthetic morning routines.",
        defaultPacing = "Upbeat Lo-Fi chill, seamless motion transitions, warm color grade",
        suggestedHook = "This is what $30 a night gets you in Bali vs New York...",
        category = "Lifestyle & DIY",
        defaultTopic = "How to fly business class for the price of economy using hidden points",
        defaultHashtags = listOf("#travel", "#wanderlust", "#travelhacks", "#aesthetic", "#explore")
    ),
    COOKING_FOOD(
        id = "cooking_food",
        displayName = "60-Second Viral Recipes",
        emoji = "🍳",
        description = "Sizzling ASMR cooking, 4-ingredient desserts, secret restaurant marinades, knife skills.",
        defaultPacing = "Sizzling pan ASMR, crunchy bite sound effect, macro cheese pull",
        suggestedHook = "The crispy potato hack that Michelin chefs refuse to teach you...",
        category = "Lifestyle & DIY",
        defaultTopic = "Crispy garlic butter smashed potatoes in under 10 minutes",
        defaultHashtags = listOf("#food", "#recipe", "#cooking", "#foodie", "#easyrecipe")
    ),
    CAR_AUTOMOTIVE(
        id = "car_automotive",
        displayName = "Supercars & DIY Mechanic",
        emoji = "🏎️",
        description = "Used car inspection red flags, engine sound revs, manual transmission heel-toe, DIY oil changes.",
        defaultPacing = "Exhaust rev decibels, ratchet wrench clicks, underneath-chassis flashlight POV",
        suggestedHook = "The 3 warning signs a used car dealership rolled back the odometer...",
        category = "Lifestyle & DIY",
        defaultTopic = "The 3 warning signs a used car dealership rolled back the odometer",
        defaultHashtags = listOf("#cars", "#automotive", "#supercar", "#mechanic", "#diycar")
    ),
    WOODWORKING_DIY(
        id = "woodworking_diy",
        displayName = "Woodworking & Workshop DIY",
        emoji = "🔨",
        description = "Japanese mortise & tenon joinery, epoxy river tables, chisel sharpening, garage workshop setup.",
        defaultPacing = "Wood shavings peeling ASMR, table saw crisp cut, smooth oil finish glide",
        suggestedHook = "Why Japanese timber joinery holds together for 1,000 years without nails...",
        category = "Lifestyle & DIY",
        defaultTopic = "Why Japanese timber joinery holds together for 1,000 years without nails",
        defaultHashtags = listOf("#woodworking", "#diy", "#carpentry", "#maker", "#woodcraft")
    ),
    HOME_DECOR(
        id = "home_decor",
        displayName = "Interior Design & Room Makeovers",
        emoji = "🛋️",
        description = "Small apartment lighting secrets, IKEA hacks, paint color rules, aesthetic shelving styling.",
        defaultPacing = "Before/after wipe transitions, warm mood lighting fades, cozy lo-fi beat",
        suggestedHook = "The lighting mistake that makes small living rooms look cheap and cramped...",
        category = "Lifestyle & DIY",
        defaultTopic = "The lighting mistake that makes small living rooms look cheap and cramped",
        defaultHashtags = listOf("#homedecor", "#interiordesign", "#roommakeover", "#diyhome", "#aesthetic")
    ),
    BEAUTY_SKINCARE(
        id = "beauty_skincare",
        displayName = "Skincare Science & Glow-Up",
        emoji = "✨",
        description = "Active ingredient layering, barrier repair, sunscreen UV camera tests, budget dupes.",
        defaultPacing = "Macro texture dropper drip, UV camera comparisons, dewy skin glow highlights",
        suggestedHook = "Dermatologist reveals the only 3 skincare ingredients that actually reverse aging...",
        category = "Lifestyle & DIY",
        defaultTopic = "Dermatologist reveals the only 3 skincare ingredients that actually reverse aging",
        defaultHashtags = listOf("#skincare", "#beauty", "#glowup", "#skincaretips", "#dermatology")
    ),
    PETS_TRAINING(
        id = "pets_training",
        displayName = "Dog Training & Puppy Behavior",
        emoji = "🐕",
        description = "Loose leash walking, stopping barking at doorbells, mental enrichment games, puppy biting fixes.",
        defaultPacing = "Clicker sound effect, treat reward timing, happy dog tail wags",
        suggestedHook = "How to teach your dog to stop pulling the leash in under 3 minutes...",
        category = "Lifestyle & DIY",
        defaultTopic = "How to teach your dog to stop pulling the leash in under 3 minutes",
        defaultHashtags = listOf("#dogtraining", "#puppy", "#dogs", "#pettraining", "#dogbehavior")
    ),
    COFFEE_BARISTA(
        id = "coffee_barista",
        displayName = "Espresso & Specialty Coffee",
        emoji = "☕",
        description = "Dialing in espresso grind size, latte art swans, V60 pour-over agitation, cold brew ratios.",
        defaultPacing = "Espresso extraction bottomless portafilter macro, milk steaming hiss, cup clink",
        suggestedHook = "Why your home espresso tastes sour: The 1:2 ratio rule explained...",
        category = "Lifestyle & DIY",
        defaultTopic = "Why your espresso tastes bitter and sour: Dialing in grind size like a pro",
        defaultHashtags = listOf("#coffee", "#espresso", "#barista", "#specialtycoffee", "#latteart")
    );

    companion object {
        val ALL_CATEGORIES: List<String> = listOf(
            "All",
            "Tech & Software",
            "Finance & Business",
            "Education & Science",
            "Story & Mystery",
            "Health & Sports",
            "Creative & Pop",
            "Lifestyle & DIY"
        )
    }
}
