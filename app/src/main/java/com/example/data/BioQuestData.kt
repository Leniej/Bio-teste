package com.example.data

data class Question(
    val id: Int,
    val axis: String,
    val subArea: String,
    val enunciado: String,
    val alternativas: Map<String, String>,
    val correta: String,
    val gabaritoComentado: String,
    val autor: String,
    val bibliografia: String
)

data class Boss(
    val id: Int,
    val name: String,
    val title: String,
    val defeatTitle: String,
    val hp: Int,
    val lives: Int,
    val timeLimit: Int,
    val emoji: String,
    val color: String
)

data class ItemStore(
    val id: String,
    val name: String,
    val cost: Int,
    val emoji: String,
    val description: String,
    val type: String, // "powerup" or "badge"
    val maxDaily: Int
)

data class BioTitle(
    val id: String,
    val name: String,
    val category: String,
    val color: androidx.compose.ui.graphics.Color
)

object BioQuestData {
    val currencyName = "Jeni"

    val defaultTitles = listOf(
        BioTitle("t0", "Pesquisador Jr", "Iniciante", androidx.compose.ui.graphics.Color(0xFF64748b)),
        BioTitle("t1", "Encarnação de Mendel", "Genética Mendeliana", androidx.compose.ui.graphics.Color(0xFFf59e0b)),
        BioTitle("t2", "Agente Fiscal de UCs", "Conservação e Ecologia", androidx.compose.ui.graphics.Color(0xFF06b6d4)),
        BioTitle("t3", "Guardião dos Manguezais", "Ecossistemas Costeiros", androidx.compose.ui.graphics.Color(0xFF10b981)),
        BioTitle("t4", "Mago do ATP", "Fisiologia Celular", androidx.compose.ui.graphics.Color(0xFFec4899)),
        BioTitle("t5", "Sentinela da Selva", "Zoologia e Ofidismo", androidx.compose.ui.graphics.Color(0xFF84cc16)),
        BioTitle("t6", "Mestre da Clorofila", "Botânica", androidx.compose.ui.graphics.Color(0xFFeab308))
    )

    val bosses = listOf(
        Boss(0, "Dona Hélice", "Mutante do DNA e Replicação", "Matador de Dona Hélice", 3, 2, 45, "🧬", "#f472b6"),
        Boss(1, "Gotinha Eco", "Titã dos Manguezais", "Matador de Gotinha Eco", 4, 2, 40, "🌎", "#38bdf8"),
        Boss(2, "Broto Faísca", "Rainha Estomática", "Matador de Broto Faísca", 4, 2, 35, "🌱", "#84cc16"),
        Boss(3, "Polvo Pipoca", "Kraken dos Estuários", "Matador de Polvo Pipoca", 5, 1, 30, "🐙", "#c084fc"),
        Boss(4, "Mica Micróbia", "Lorde Patógeno e Bactérias", "Matador de Mica Micróbia", 5, 1, 25, "🦠", "#fbbf24"),
        Boss(5, "Prof. Lume", "A Banca Suprema", "Matador do Prof. Lume", 6, 1, 20, "💡", "#fb7185")
    )

    val items = listOf(
        ItemStore("p1", "Escudo Anti-Erro", 30, "🛡️", "Protege contra perda de vida em caso de erro.", "powerup", 3),
        ItemStore("p2", "Dica do Professor", 25, "💡", "Revela a referência bibliográfica da questão.", "powerup", 3),
        ItemStore("p3", "Corte 50:50", 20, "✂️", "Elimina duas alternativas incorretas.", "powerup", 3),
        ItemStore("p4", "Dobro de Jeni", 40, "⭐", "Duplica os pontos ganhos na próxima rodada.", "powerup", 3),

        ItemStore("s1", "Pikachu-Leaf", 60, "⚡🌿", "Badge lendária do rato elétrico botânico.", "badge", 1),
        ItemStore("s2", "Charmander-Fire", 70, "🔥🧬", "Badge do fogo mitocondrial puro.", "badge", 1),
        ItemStore("s3", "Bulbasaur-Vine", 70, "🌱🍃", "Badge do broto fotossintético estomático.", "badge", 1),
        ItemStore("s4", "Mewtwo-Gene", 100, "🧪🔬", "Badge do genoma clonado supremo.", "badge", 1),
        ItemStore("s5", "Squirtle-Aqua", 70, "💧🐙", "Badge do fluxo osmótico costeiro.", "badge", 1),
        ItemStore("s6", "Snorlax-Cell", 90, "💤🦠", "Badge da reserva energética celular de ATP.", "badge", 1)
    )

    val subAreasMap = mapOf(
        "Genética & Molecular" to listOf("Genética Mendeliana", "Biologia Molecular", "Genética de Populações", "Citogenética e Mutações", "Biotecnologia"),
        "Ecologia & Ambiental" to listOf("Ecologia de Comunidades", "Conservação", "Ecossistemas Costeiros e Manguezais"),
        "Botânica & Fisiologia" to listOf("Fisiologia Vegetal", "Anatomia e Adaptações Vegetais"),
        "Zoologia" to listOf("Invertebrados", "Vertebrados", "Serpentes e Ofidismo"),
        "Microbiologia & Parasitologia" to listOf("Microbiologia", "Parasitologia e Vetores"),
        "Educação & Didática" to listOf("Ensino de Ciências", "Inclusão", "Alfabetização Científica")
    )

    val questions = listOf(
        Question(101, "Genética & Molecular", "Genética de Populações", "Em uma população em equilíbrio de Hardy-Weinberg, se q² = 0,04, qual a frequência de heterozigotos?", mapOf("A" to "4%", "B" to "16%", "C" to "32%", "D" to "48%", "E" to "64%"), "C", "2pq = 2 * 0,8 * 0,2 = 0,32 (32%).", "A. J. Griffiths", "Griffiths Introduction to Genetics, 2016."),
        Question(102, "Genética & Molecular", "Biologia Molecular", "Qual modificação protege a extremidade 5' do mRNA eucariótico?", mapOf("A" to "Cauda Poli-A", "B" to "Cap de 7-metilguanosina", "C" to "Splicing", "D" to "Poliadenilação", "E" to "Desacetilação"), "B", "O Cap 5' protege contra exonucleases.", "Bruce Alberts", "Molecular Biology of the Cell, 2017."),
        Question(103, "Genética & Molecular", "Citogenética e Mutações", "A Síndrome de Down (Trissomia 21) é causada primordialmente por:", mapOf("A" to "Inversão", "B" to "Translocação", "C" to "Não disjunção na meiose I materna", "D" to "Deleção", "E" to "Duplicação"), "C", "Cerca de 95% decorre de não disjunção na meiose I.", "D. P. Snustad", "Genetics, 2017."),
        Question(104, "Genética & Molecular", "Biotecnologia", "Na PCR, qual a função da etapa de anelamento?", mapOf("A" to "Desnaturar DNA", "B" to "Parear primers", "C" to "Polimerizar", "D" to "Ligar fitas", "E" to "Purificar"), "B", "Primers hibridizam com o molde.", "Kary Mullis", "Recombinant DNA, 2015."),
        Question(105, "Genética & Molecular", "Genética Mendeliana", "Cruzamento teste serve para:", mapOf("A" to "Determinar homozigose ou heterozigose", "B" to "Aumentar mutações", "C" to "Duplicar cromossomos", "D" to "Mapear plasmídeos", "E" to "Isolar DNA"), "A", "Cruzamento com recessivo homozigoto.", "Gregor Mendel", "Mendelian Genetics."),
        Question(106, "Genética & Molecular", "Biologia Molecular", "A enzima responsável pela síntese de RNA a partir de DNA é:", mapOf("A" to "DNA Polimerase", "B" to "RNA Polimerase", "C" to "Helicase", "D" to "Ligase", "E" to "Topoisomerase"), "B", "RNA polimerase transcreve o RNA.", "Watson & Crick", "Molecular Biology."),

        Question(201, "Ecologia & Ambiental", "Ecossistemas Costeiros e Manguezais", "Qual função das raízes pneumatóforos nos manguezais?", mapOf("A" to "Absorção de sal", "B" to "Respiração radicular em solo hipoxico", "C" to "Fixação de nitrogênio", "D" to "Secreção de glicose", "E" to "Polinização"), "B", "Pneumatóforos realizam trocas gasosas.", "Mariano Neto", "Mangrove Ecology, 2019."),
        Question(202, "Ecologia & Ambiental", "Ecologia de Comunidades", "Espécies-chave exercem impacto:", mapOf("A" to "Sempre menor que sua abundância", "B" to "Desproporcionalmente grande na comunidade", "C" to "Nulo", "D" to "Apenas em desertos", "E" to "Exclusivo em parasitas"), "B", "Efeito forte na organização ecológica.", "Robert Paine", "Community Ecology, 2007."),
        Question(203, "Ecologia & Ambiental", "Conservação", "Unidades de Proteção Integral (SNUC) admitem:", mapOf("A" to "Uso direto comercial", "B" to "Uso indireto (pesquisa e ecoturismo)", "C" to "Mineração", "D" to "Pecuária extensiva", "E" to "Urbanização"), "B", "Apenas uso indireto sem consumo.", "MMA", "Lei 9.985/2000."),
        Question(204, "Ecologia & Ambiental", "Ecossistemas Costeiros e Manguezais", "Estuários destacam-se como berçários naturais porque:", mapOf("A" to "Possuem alta produtividade primária e abrigo", "B" to "São estéreis", "C" to "Não possuem nutrientes", "D" to "Apresentam salinidade constante", "E" to "Impedem reprodução de peixes"), "A", "Ricos em matéria orgânica e nutrientes.", "Odum", "Fundamentals of Ecology."),
        Question(205, "Ecologia & Ambiental", "Ecologia de Comunidades", "Sucessão ecológica primária inicia-se em:", mapOf("A" to "Solo agrícola", "B" to "Substrato totalmente novo (rocha nua)", "C" to "Floresta queimada", "D" to "Lago eutrofizado", "E" to "Pastagem"), "B", "Áreas sem solo pré-existente.", "Clements", "Ecological Succession."),

        Question(301, "Botânica & Fisiologia", "Fisiologia Vegetal", "Plantas CAM adaptam-se a ambientes secos porque:", mapOf("A" to "Abrem estômatos à noite", "B" to "Dispensam água", "C" to "Não fazem fotossíntese", "D" to "Vivem submersas", "E" to "Possuem folhas largas"), "A", "Reduzem perda de água diurna.", "Lincoln Taiz", "Plant Physiology, 2017."),
        Question(302, "Botânica & Fisiologia", "Anatomia e Adaptações Vegetais", "Em plantas C4, a separação espacial ocorre entre:", mapOf("A" to "Xilema e floema", "B" to "Mesofilo e bainha do feixe", "C" to "Raiz e caule", "D" to "Epiderme e estômato", "E" to "Floema e câmbio"), "B", "Fixação no mesofilo e Calvin na bainha.", "Ray Evert", "Plant Biology, 2014."),
        Question(303, "Botânica & Fisiologia", "Fisiologia Vegetal", "O transporte de água e minerais no xilema é impulsionado principalmente por:", mapOf("A" to "Pressão positiva radicular e transpiração foliar", "B" to "Contração muscular", "C" to "Bombeamento ativo de ATP", "D" to "Gravidade", "E" to "Fotossíntese direta"), "A", "Teoria da tensão-coesão-adesão.", "Taiz & Zeiger", "Plant Physiology."),
        Question(304, "Botânica & Fisiologia", "Anatomia e Adaptações Vegetais", "Os estômatos abrem-se quando:", mapOf("A" to "K+ entra nas células guardas e o potencial hídrico diminui", "B" to "K+ sai das células guardas", "C" to "Há déficit hídrico extremo", "D" to "A temperatura passa de 40°C", "E" to "Ocorre murcha"), "A", "Entrada de solutos gera turgor.", "Raven", "Biology of Plants."),

        Question(401, "Zoologia", "Invertebrados", "O sistema ambulacral é característico do filo:", mapOf("A" to "Porifera", "B" to "Cnidaria", "C" to "Echinodermata", "D" to "Mollusca", "E" to "Annelida"), "C", "Exclusivo de equinodermos.", "Richard Brusca", "Invertebrates, 2018."),
        Question(402, "Zoologia", "Serpentes e Ofidismo", "O acidente crotálico caracteriza-se por:", mapOf("A" to "Ação neurotóxica, miotóxica e coagulante", "B" to "Necrose local severa", "C" to "Hemorragia digestiva grave", "D" to "Ausência de sintomas", "E" to "Paralisia cardíaca instantânea"), "A", "Veneno de cascavel gera miólise e neurotoxidez.", "Vital Brazil", "Venomous Animals."),
        Question(403, "Zoologia", "Vertebrados", "A respiração cutânea é predominante em:", mapOf("A" to "Aves", "B" to "Mamíferos", "C" to "Anfíbios adultos", "D" to "Répteis", "E" to "Teleósteos"), "C", "Anfíbios utilizam a pele altamente vascularizada.", "Hickman", "Zoology."),
        Question(404, "Zoologia", "Invertebrados", "A excreção por túbulos de Malpighi é encontrada em:", mapOf("A" to "Artrópodes (insetos e aracnídeos)", "B" to "Anelídeos", "C" to "Moluscos cefalópodes", "D" to "Poríferos", "E" to "Equinodermos"), "A", "Túbulos de Malpighi em insetos.", "Brusca", "Invertebrates."),

        Question(501, "Microbiologia & Parasitologia", "Parasitologia e Vetores", "O principal vetor urbano da dengue no Brasil é:", mapOf("A" to "Anopheles darlingi", "B" to "Aedes aegypti", "C" to "Culex quinquefasciatus", "D" to "Lutzomyia longipalpis", "E" to "Triatoma infestans"), "B", "Aedes aegypti transmite dengue, zika e chikungunya.", "Rey", "Parasitologia, 2008."),
        Question(502, "Microbiologia & Parasitologia", "Microbiologia", "Bactérias do gênero Rhizobium realizam:", mapOf("A" to "Fixação biológica de nitrogênio em leguminosas", "B" to "Fermentação lática", "C" to "Produção de antibióticos", "D" to "Respiração anaeróbica estrita", "E" to "Desaminação proteica"), "A", "Mutualismo em nódulos radiculares.", "Michael Madigan", "Brock Biology of Microorganisms."),
        Question(503, "Microbiologia & Parasitologia", "Parasitologia e Vetores", "O agente causal da Doença de Chagas é:", mapOf("A" to "Plasmodium falciparum", "B" to "Trypanosoma cruzi", "C" to "Leishmania braziliensis", "D" to "Schistosoma mansoni", "E" to "Ascaris lumbricoides"), "B", "Transmitido por triatomíneos.", "Neiva & Lent", "Chagas Disease."),

        Question(601, "Educação & Didática", "Ensino de Ciências", "O Ensino de Ciências por Investigação prioriza:", mapOf("A" to "Memorização de conceitos", "B" to "Formulações de hipóteses e análise de evidências", "C" to "Aulas expositivas passivas", "D" to "Eliminação de experimentos", "E" to "Uso exclusivo de cartilhas"), "B", "Estudante protagonista na resolução de problemas.", "Anna Maria P. Carvalho", "Ensino de Ciências por Investigação, 2018."),
        Question(602, "Educação & Didática", "Alfabetização Científica", "A Alfabetização Científica visa:", mapOf("A" to "Formar pesquisadores profissionais na infância", "B" to "Promover cidadania e tomada de decisão consciente", "C" to "Eliminar saberes tradicionais", "D" to "Decorar a tabela periódica", "E" to "Substituir a filosofia"), "B", "Compreensão da ciência na sociedade.", "Attico Chassot", "Alfabetização Científica, 2018."),
        Question(603, "Educação & Didática", "Inclusão", "A Educação Inclusiva na biologia pressupõe:", mapOf("A" to "Adaptação metodológica e acessibilidade curricular", "B" to "Isolamento de alunos", "C" to "Currículo rígido sem flexibilização", "D" to "Aulas exclusivamente teóricas", "E" to "Eliminação de avaliações práticas"), "A", "Garantir acesso e participação a todos.", "MEC", "Diretrizes Nacionais de Educação Especial.")
    )
}
