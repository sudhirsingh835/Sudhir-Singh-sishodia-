package com.example.data

data class TopicNotes(
    val id: String,
    val title: String,
    val contentMarkdown: String, // We will parse headers like # and bullet points customly for that notebook sketch style!
    val handDrawnSketchType: SketchType? = null
)

enum class SketchType {
    FLOWER_STIGMA, PUNNETT_GEN, DNA_COMPLEMENT, PCR_STEP, ANTIBODY_Y
}

data class Question(
    val id: String,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Hotspot(
    val id: String,
    val relativeX: Float, // 0f to 1f inside canvas
    val relativeY: Float,
    val title: String,
    val description: String
)

data class DiagramInfo(
    val id: String,
    val title: String,
    val description: String,
    val mainConcept: String,
    val hotspots: List<Hotspot>
)

data class Chapter(
    val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val topics: List<TopicNotes>,
    val quizQuestions: List<Question>,
    val diagram: DiagramInfo
)

object BiologyCurriculum {
    val chapters = listOf(
        Chapter(
            id = "chapter_1",
            title = "Sexual Reproduction in Flowering Plants",
            category = "Reproduction",
            summary = "Pollen-pistil interactions, double fertilization, and post-fertilization events critical for plant reproduction.",
            topics = listOf(
                TopicNotes(
                    id = "c1_t1",
                    title = "Structure of Flower & Stamen",
                    contentMarkdown = """
                    ## Stamen & Microsporogenesis
                    * A flower is the reproductive organ of angiosperms consisting of Calyx, Corolla, Androecium (Stamens), and Gynoecium (Carpels).
                    * **Stamen (Androecium)**: Contains **Anther** (bilobed, dithecous structure) and a **Filament**.
                    * **Microsporogenesis**: The process of formation of microspores from a pollen mother cell (PMC) through **meiosis**.
                    * Each microspore tetrad develops into an independent **Pollen Grain**.
                    
                    ## Structure of Pollen Grain:
                    * **Exine**: Outer tough layer made of **Sporopollenin** (one of the most resistant organic organic materials known; survives acids, high temp, enzymes). Contains *germ pores* where sporopollenin is absent.
                    * **Intine**: Inner thin cellulose-pectin layer.
                    * **Vegetative Cell**: Large cell with abundant food reserve.
                    * **Generative Cell**: Small spindle cell floating in vegetative cytoplasm; divides mitotically to form **two male gametes**.
                    """.trimIndent(),
                    handDrawnSketchType = SketchType.FLOWER_STIGMA
                ),
                TopicNotes(
                    id = "c1_t2",
                    title = "Pistil & Megasporogenesis",
                    contentMarkdown = """
                    ## Gynoecium (Pistil/Carpel)
                    Consists of three parts:
                    1. **Stigma**: Platform for accepting pollen grains.
                    2. **Style**: Elongated slender stalk underneath stigma.
                    3. **Ovary**: Swollen basal portion containing **ovules (Megasporangia)** attached to placenta.
                    
                    ## Megasporogenesis & Female Gametophyte
                    * Process of megaspore formation from Megaspore Mother Cell (MMC) via meiosis.
                    * Out of 4 megaspores formed, **3 degenerate** and only **1 survives (Functional Megaspore)**.
                    * **Explanatory Note**: Monosporic development. The single nucleus undergoes 3 successive mitotic divisions to form an **8-nucleate, 7-celled Embryo Sac**:
                      - **Egg Apparatus**: 2 Synergids (with filiform apparatus to guide pollen tube) + 1 Egg Cell (at Micropylar end).
                      - **Antipodals**: 3 cells located at Chalazal end.
                      - **Central Cell**: Contains 2 Polar Nuclei.
                    """.trimIndent()
                ),
                TopicNotes(
                    id = "c1_t3",
                    title = "Double Fertilization Process",
                    contentMarkdown = """
                    ## The Double Fertilization Event
                    This is a **unique characteristic of Angiosperms**!
                    
                    1. **Syngamy (True Fertilization)**:
                       - One male gamete (n) fuses with the Egg cell (n).
                       - Result: **Zygote (2n)** which develops into the embryo.
                       
                    2. **Triple Fusion**:
                       - The second male gamete (n) migrates to interest central cell and fuses with **two polar nuclei (2n)**.
                       - Result: **Primary Endosperm Nucleus (PEN) (3n)**.
                       
                    * Since two types of fusions occur in an embryo sac, it is called **Double Fertilization**!
                    * The central cell becomes the Primary Endosperm Cell (PEC) and develops into nutritive **endosperm** (provides nutrition to developing embryo).
                    """.trimIndent()
                )
            ),
            quizQuestions = listOf(
                Question(
                    id = "c1_q1",
                    questionText = "What highly resistant organic material makes up the outer hard exine of pollen grains?",
                    options = listOf("Cellulose", "Sporopollenin", "Pectin", "Chitin"),
                    correctIndex = 1,
                    explanation = "Sporopollenin is extremely resistant and protects pollen grains against harsh physical/chemical environments. No enzyme that degrades sporopollenin is currently known."
                ),
                Question(
                    id = "c1_q2",
                    questionText = "How many cells and nuclei are present in a fully matured typical female embryo sac of Angiosperms?",
                    options = listOf("8-celled and 8-nucleate", "7-celled and 8-nucleate", "8-celled and 7-nucleate", "7-celled and 7-nucleate"),
                    correctIndex = 1,
                    explanation = "A matured embryo sac is 7-celled (3 antipodals, 2 synergids, 1 egg, and 1 large central cell) but has 8 nuclei because the central cell holds 2 polar nuclei."
                ),
                Question(
                    id = "c1_q3",
                    questionText = "What is Triple Fusion in plants?",
                    options = listOf(
                        "Fusion of three somatic cells in ovary",
                        "Fusion of one male gamete with synergids",
                        "Fusion of one male gamete with two polar nuclei",
                        "Fusion of pollen grain with stigma"
                    ),
                    correctIndex = 2,
                    explanation = "Triple fusion is the fusion of the second haploid male gamete with the two diploid polar nuclei to form the triploid (3n) Primary Endosperm Nucleus (PEN)."
                ),
                Question(
                    id = "c1_q4",
                    questionText = "Which cell division occurs in the generative cell of a pollen grain to form the two male gametes?",
                    options = listOf("Meiosis", "Mitosis", "Amitosis", "No division"),
                    correctIndex = 1,
                    explanation = "The generative cell undergoes mitotic division (mitosis) to form two male gametes inside the pollen tube or pollen grain."
                ),
                Question(
                    id = "c1_q5",
                    questionText = "What is the primary function of the Filiform Apparatus in the synergids?",
                    options = listOf(
                        "Protect the egg cell from pathogens",
                        "Synthesize endosperm directly",
                        "Guide the entry of the incoming pollen tube",
                        "Prevent self-pollination vectors"
                    ),
                    correctIndex = 2,
                    explanation = "The filiform apparatus consists of finger-like projections in synergids that chemical attract and guide the growing pollen tube into the embryo sac."
                )
            ),
            diagram = DiagramInfo(
                id = "diag_flower",
                title = "Interactive Flower Fertilization Anatomy",
                description = "Explore the detailed internal structures of a flowering plant carpel during fertilization.",
                mainConcept = "Pollen grain lands on stigma, germinates into pollen tube, travels down the style, enters the micropylar pore of the ovule, and executes Double Fertilization.",
                hotspots = listOf(
                    Hotspot("h_stigma", 0.5f, 0.18f, "Stigma (Sticky Platform)", "The receptive top surface of the carpel. It produces chemical secretions that stimulate compatible pollen grains to germinate and sprout a pollen tube."),
                    Hotspot("h_style", 0.5f, 0.40f, "Style (Conducting Path)", "The long tube connects stigma to ovary. The pollen tube digests its path downwards through specialized transmitting tissue to carry male gametes."),
                    Hotspot("h_pollen_tube", 0.58f, 0.44f, "Pollen Tube Growth", "A cell elongation carrying 2 non-motile male gametes. It grows selectively downwards, guided by chemotropic signals released by the synergids."),
                    Hotspot("h_ovary", 0.5f, 0.72f, "Ovary (Basal Chamber)", "The swollen bottom containing ovules. On successful fertilization, the ovary wall matures into a fruit, and the ovules become seeds."),
                    Hotspot("h_ovule", 0.42f, 0.75f, "Ovule & Embryo Sac", "Contains the egg apparatus and central cell. Employs double fertilization to yield a diploid zygote and nutritive triploid endosperm.")
                )
            )
        ),
        Chapter(
            id = "chapter_2",
            title = "Principles of Inheritance and Variation",
            category = "Genetics",
            summary = "Explore Mendelian laws, monohybrid and dihybrid crosses, incomplete dominance, and chromosomal disorders.",
            topics = listOf(
                TopicNotes(
                    id = "c2_t1",
                    title = "Mendel's Laws & Monohybrid Cross",
                    contentMarkdown = """
                    ## Gregor Mendel’s Discoveries
                    * Conducted hybridization experiments on garden peas (*Pisum sativum*) for 7 years (1856-1863).
                    * Proposed 3 fundamental laws:
                      1. **Law of Dominance**: In a dissimilar pair of factors, one member of the pair dominates (dominant) the other (recessive).
                      2. **Law of Segregation**: Alleles do not show blending; they separate during gamete formation so each gamete gets only one allele (Gametes are pure!).
                      3. **Law of Independent Assortment**: Alleles of two different traits segregate independently of each other (True for dihybrid cross).
                    
                    ## Monohybrid Inheritance: Tall (T) vs Dwarf (t)
                    * **Parental (P)**: Tall (TT) x Dwarf (tt)
                    * **F1 Generation**: All Tall (Tt) (heterozygous)
                    * **F2 Generation (Selfed Tt x Tt)**:
                      - *Phenotypic Ratio*: **3 Tall : 1 Dwarf** (3:1)
                      - *Genotypic Ratio*: **1 TT : 2 Tt : 1 tt** (1:2:1)
                    """.trimIndent(),
                    handDrawnSketchType = SketchType.PUNNETT_GEN
                ),
                TopicNotes(
                    id = "c2_t2",
                    title = "Non-Mendelian & Sex Determination",
                    contentMarkdown = """
                    ## Exceptions to Mendelian Laws
                    
                    1. **Incomplete Dominance**: F1 hybrid is an *intermediate* blend.
                       - *Example*: Snapdragon / Four o'clock flower (*Mirabilis jalapa*).
                       - Red (RR) x White (rr) → Pink (Rr).
                       - F2 phenotypic and genotypic ratio are **both 1:2:1** (1 Red, 2 Pink, 1 White)!
                       
                    2. **Codominance**: Both alleles express themselves simultaneously.
                       - *Example*: Human **ABO Blood Group** controlled by Gene I (IA, IB, i).
                       - IA and IB are codominant. Both are completely dominant over i.
                       
                    ## Sex Determination Systems
                    * **XX-XY System**: Humans, Drosophila (Male heterogamety: XY).
                    * **XX-XO System**: Roundworms, Grasshoppers (Male lacks Y).
                    * **ZZ-ZW System**: Birds (Female heterogamety: ZW).
                    * **Haplodiploid System**: Honey bees (Queen/Worker 2n = 32, Drones n = 16).
                    """.trimIndent()
                ),
                TopicNotes(
                    id = "c2_t3",
                    title = "Genetic & Chromosomal Disorders",
                    contentMarkdown = """
                    ## Mendelian Disorders (Gene Mutations)
                    * **Haemophilia**: Sex-linked recessive disorder (bleeder's disease) where simple cuts result in non-stop bleeding because of defective clotting proteins.
                    * **Sickle Cell Anaemia**: Autosomal recessive. Point mutation in Hb gene at **codon 6 of beta-globin chain (GAG changes to GUG)**, substituting Glutamic acid with Valine. RBCs shape becomes crescent sickle-shaped under low O2!
                    * **Phenylketonuria (PKU)**: Inborn error of phenylalanine hydroxylase deficiency; phenylalanine accumulates as phenylpyruvic acid resulting in mental retardation.
                    
                    ## Chromosomal Disorders (Aneuploidy)
                    * **Down’s Syndrome**: Trisomy of Chromosome **21** (Flat face, furrowed tongue, mental disability).
                    * **Klinefelter’s Syndrome**: Karyotype **47, XXY** (Sterile males, feminine development like gynaecomastia).
                    * **Turner’s Syndrome**: Karyotype **45, XO** (Sterile girls, rudimentary ovaries, webbed neck).
                    """.trimIndent()
                )
            ),
            quizQuestions = listOf(
                Question(
                    id = "c2_q1",
                    questionText = "Which disorder is caused by a point mutation yielding Valine instead of Glutamic acid at the 6th position of the beta-globin chain?",
                    options = listOf("Haemophilia", "Sickle Cell Anaemia", "Thalassemia", "Down's Syndrome"),
                    correctIndex = 1,
                    explanation = "Sickle Cell Anaemia occurs due to a single nucleotide substitution (A to U in GAG -> GUG codon) causing Glutamic Acid -> Valine at codon 6 of beta-globin chain."
                ),
                Question(
                    id = "c2_q2",
                    questionText = "What is the genotypic ratio of F2 generation in a monohybrid Mendelian cross?",
                    options = listOf("3:1", "9:3:3:1", "1:2:1", "1:1:1:1"),
                    correctIndex = 2,
                    explanation = "The F2 genotypic ratio is 1:2:1 (1 homozygous Tall TT, 2 heterozygous Tall Tt, and 1 homozygous dwarf tt)."
                ),
                Question(
                    id = "c2_q3",
                    questionText = "Which sex determination system operates in Birds where females undergo heterogamety?",
                    options = listOf("XX-XY", "ZZ-ZW", "XX-XO", "Haplo-diploid"),
                    correctIndex = 1,
                    explanation = "In birds, female heterogamety dictates sex: females are ZW (producing two kinds of eggs) while males are homogametic ZZ."
                ),
                Question(
                    id = "c2_q4",
                    questionText = "How many chromosomes are present in a person suffering from Klinefelter's Syndrome?",
                    options = listOf("45", "46", "47", "48"),
                    correctIndex = 2,
                    explanation = "Klinefelter's syndrome has karyotype 47, XXY. It's caused by the nondisjunction of sex chromosomes resulting in an extra X chromosome in males."
                ),
                Question(
                    id = "c2_q5",
                    questionText = "In Snapdragon, what is the F2 phenotypic ratio of crossing Red (RR) and White (rr) parents?",
                    options = listOf("3:1", "9:7", "1:2:1", "1:1"),
                    correctIndex = 2,
                    explanation = "Snapdragon displays Incomplete Dominance. RR x rr yields Rr (pink) in F1. When selfed, F2 yields 1 Red (RR) : 2 Pink (Rr) : 1 White (rr). Hence the ratio is 1:2:1."
                )
            ),
            diagram = DiagramInfo(
                id = "diag_cross",
                title = "Interactive Mendel cross simulator",
                description = "Perform monohybrid genetic crosses instantly by clicking alleles.",
                mainConcept = "See how alleles segregate independently in custom Punnett Squares.",
                hotspots = listOf(
                    Hotspot("h_allele_t", 0.35f, 0.25f, "Tall Allele (T)", "Dominant gene trait. It masks the presence of dwarf allele when heterozygous."),
                    Hotspot("h_allele_v", 0.35f, 0.45f, "Dwarf Allele (t)", "Recessive trait allele. Expressed visually only in homozygous condition (tt)."),
                    Hotspot("h_punnett", 0.55f, 0.55f, "Punnett Square Matrix", "A visual grid designed by Reginald Punnett used to calculate expected genotypes of offspring."),
                    Hotspot("h_f1", 0.55f, 0.35f, "F1 Generation (Tt)", "Heterozygous hybrid offspring embodying dominant tall phenotype but carrying recessive dwarf allele."),
                    Hotspot("h_ratio", 0.55f, 0.78f, "Phenotypic Ratio 3:1", "F2 offspring display 75% Tall group (TT, Tt) and 25% Dwarf group (tt).")
                )
            )
        ),
        Chapter(
            id = "chapter_3",
            title = "Molecular Basis of Inheritance",
            category = "Molecular Biology",
            summary = "Deep dive into DNA macromolecule structures, Watson-Crick model, replication, translation, and Lac Operon regulation.",
            topics = listOf(
                TopicNotes(
                    id = "c3_t1",
                    title = "DNA Structure & Verpackung",
                    contentMarkdown = """
                    ## The DNA Double Helix
                    * DNA (Deoxyribonucleic Acid) is a long polymer of nucleotides.
                    * **Nucleotide**: Nitrogenous Base + Pentose Sugar + Phosphate.
                      - *Purines*: Adenine (A), Guanine (G).
                      - *Pyrimidines*: Cytosine (C), Thymine (T) [Uracil (U) in RNA].
                    * **Watson and Crick Model (1953)**:
                      - Double-stranded anti-parallel helix (5' to 3' and 3' to 5' polarity).
                      - Backbone made of sugar-phosphate; bases project inside.
                      - **Base Pairing rule**: A pairs with T via **2 Hydrogen bonds** (A with T); G pairs with C via **3 Hydrogen bonds** (G with C).
                      - Pitch of helix: **3.4 nm** (contains 10 base pairs, spacing of 0.34 nm).
                    
                    ## DNA Packaging (Nucleosome)
                    * DNA is acidic and negatively charged (due to phosphate groups).
                    * Histones are basic proteins rich in lysine and arginine (positively charged).
                    * **Histone Octamer** forms core wrapped by 200 bp of DNA to form a **Nucleosome**.
                    * Creates "beads-on-string" chromatin structure.
                    """.trimIndent(),
                    handDrawnSketchType = SketchType.DNA_COMPLEMENT
                ),
                TopicNotes(
                    id = "c3_t2",
                    title = "Central Dogma & DNA Replication",
                    contentMarkdown = """
                    ## The Flow of Genetic Information
                    Proposed by Francis Crick:
                    $$\text{DNA} \xrightarrow{\text{Replication}} \text{DNA} \xrightarrow{\text{Transcription}} \text{mRNA} \xrightarrow{\text{Translation}} \text{Protein}$$
                    
                    ## DNA Replication (Semi-Conservative)
                    Proven by **Meselson & Stahl (1958)** using heavy isotope $^{15}N$ in *E. coli*.
                    * **Origin of Replication (Ori)**: Point where replication begins.
                    * **Helicase**: Unwinds double helix creating a *Replication Fork*.
                    * **DNA Polymerase III**: Synthesizes new complimentary strands.
                      - Synthesizes ONLY in $5' \rightarrow 3'$ direction.
                      - **Leading Strand**: Synthesized continuously ($3' \rightarrow 5'$ template).
                      - **Lagging Strand**: Synthesized discontinuously as small **Okazaki Fragments** ($5' \rightarrow 3'$ template).
                    * **DNA Ligase**: Glues Okazaki fragments.
                    """.trimIndent()
                ),
                TopicNotes(
                    id = "c3_t3",
                    title = "Transcription & The Lac Operon",
                    contentMarkdown = """
                    ## Transcription (DNA $\rightarrow$ RNA)
                    * **Transcription Unit** consists of:
                      1. **Promoter**: RNA Polymerase binding site (upstream).
                      2. **Structural Gene**: Segment transcribed.
                      3. **Terminator**: Stop point (downstream).
                    * In Eukaryotes: Primary transcript (hnRNA) undergoes post-transcriptional processing:
                      - *Splicing*: Introns (non-coding) are removed, exons joined.
                      - *Capping*: Methylguanosine triphosphate added to $5'$ end.
                      - *Tailing*: Adenylate residues (Poly-A tail) added to $3'$ end.
                      
                    ## Lac Operon (Jacob & Monod)
                    A transcriptionally regulated polycistronic gene in prokaryotes.
                    * **i-gene**: Regulatory gene coding for **Repressor Protein**.
                    * **Promoter (p)** & **Operator (o)** zones.
                    * **Structural Genes**:
                      - *lac Z*: Codes Beta-galactosidase (converts lactose to glucose/galactose).
                      - *lac Y*: Codes Permease (increases cell permeability to lactose).
                      - *lac A*: Codes Transacetylase.
                    * **Inducer (Lactose)**: Binds to Repressor, turning it inactive. RNA Polymerase binds operator and transcribes structural genes ("ON" State).
                    """.trimIndent()
                )
            ),
            quizQuestions = listOf(
                Question(
                    id = "c3_q1",
                    questionText = "According to Chargaff's rules, if a double-stranded DNA contains 30% Adenine, what is the percentage of Cytosine?",
                    options = listOf("30%", "20%", "40%", "70%"),
                    correctIndex = 1,
                    explanation = "According to Chargaff, A = T and G = C. If A = 30%, then T = 30% (total A+T = 60%). The remaining G+C = 40%, which means G = 20% and C = 20%."
                ),
                Question(
                    id = "c3_q2",
                    questionText = "Which enzyme joins the discontinuously synthesized Okazaki fragments on the lagging strand?",
                    options = listOf("DNA Helicase", "RNA Primase", "DNA Ligase", "DNA Topoisomerase"),
                    correctIndex = 2,
                    explanation = "DNA Ligase acts as molecular glue, forming phosphodiester bonds to link the Okazaki fragments synthesized discontinuously on the lagging strand."
                ),
                Question(
                    id = "c3_q3",
                    questionText = "What experimental proof demonstrated the semi-conservative replication of DNA, and which isotopes were used?",
                    options = listOf(
                        "Hershey & Chase using Radioactive Sulfur",
                        "Griffith using Streptococcus Pneumoniae",
                        "Meselson & Stahl using 15N and 14N Nitrogen",
                        "Watson & Crick using X-ray crystallography"
                    ),
                    correctIndex = 2,
                    explanation = "Meselson and Stahl grew E. coli in heavy 15N media and transferred them to light 14N. Centrifugation in CsCl density gradients proved DNA replicates semi-conservatively."
                ),
                Question(
                    id = "c3_q4",
                    questionText = "Which gene of the Lac Operon codes for the enzyme Beta-galactosidase?",
                    options = listOf("lac Y", "lac A", "lac Z", "i-gene"),
                    correctIndex = 2,
                    explanation = "The lac Z gene transcribes Beta-galactosidase. Permease is coded by lac Y, and Transacetylase by lac A."
                ),
                Question(
                    id = "c3_q5",
                    questionText = "What chemical bonds stabilize the base pairing inside the double-twisted DNA structure?",
                    options = listOf("Phosphodiester bonds", "Peptide bonds", "Hydrogen bonds", "Glycosidic bonds"),
                    correctIndex = 2,
                    explanation = "Bases project inside the DNA helix and are stabilized securely via Hydrogen bonds. Adenine and Thymine share 2 hydrogen bonds, while Guanine and Cytosine share 3."
                )
            ),
            diagram = DiagramInfo(
                id = "diag_dna",
                title = "Interactive DNA Double Helix model",
                description = "Interact with nitrogenous bases to explore Watson-Crick double strand complementary rules.",
                mainConcept = "Double stranded DNA consists of hydrogen bonds linking nucleotide bases. A matches T, G matches C.",
                hotspots = listOf(
                    Hotspot("h_sugar_p", 0.32f, 0.35f, "Sugar-Phosphate Backbone", "The outer structural frame made of deoxyribose sugar linked by negatively charged phosphate esters with alternating 5' to 3' polarity."),
                    Hotspot("h_adenine_thymine", 0.52f, 0.28f, "Adenine-Thymine (A = T)", "Nitrogenous base pairing bound via 2 hydrogen bonds. Adenine is a purine, and Thymine is a pyrimidine."),
                    Hotspot("h_guanine_cytosine", 0.52f, 0.58f, "Guanine-Cytosine (G ≡ C)", "Nitrogenous base pairing bound via 3 strong hydrogen bonds, making GC rich regions thermally more stable."),
                    Hotspot("h_major_groove", 0.68f, 0.45f, "Major & Minor Groove", "Alternating spacing intervals along the helix axis creating gaps for transcription factor proteins to bind directly to specific base pairs."),
                    Hotspot("h_nucleos", 0.28f, 0.72f, "Nucleoside Unit", "A monomeric nitrogenous base connected covalently via an N-glycosidic linkage to pentose sugar carbon.")
                )
            )
        ),
        Chapter(
            id = "chapter_4",
            title = "Biotechnology: Principles and Processes",
            category = "Biotechnology",
            summary = "Master recombinant DNA technology, restriction enzymes, cloning vectors, PCR amplification, and gel electrophoresis.",
            topics = listOf(
                TopicNotes(
                    id = "c4_t1",
                    title = "Tools of Recombinant DNA",
                    contentMarkdown = """
                    ## Recombinant DNA Technology (rDNA)
                    Created by Stanley Cohen & Herbert Boyer (1972) by isolating antibiotic resistance gene and linking it to a plasmid vector of Salmonella.
                    
                    ## Key Tools of Biotechnology:
                    
                    1. **Restriction Enzymes (Molecular Scissors)**:
                       - Belongs to nucleases.
                       - **Endonucleases**: Cut DNA at specific palindrome sequences.
                       - *Example*: EcoRI. Recognizes sequence:
                         5'-GAATTC-3'
                         3'-CTTAAG-5'
                         Cuts DNA asymmetrically leaving sticky single-strand ends code.
                         
                    2. **Cloning Vectors (Plasmids)**:
                       - Plasmids are extra-chromosomal circular DNA in bacteria that replicate autonomously.
                       - **Important vector - pBR322** has:
                         - **Ori**: Origin of replication.
                         -  **Selectable Markers**: Antibiotic resistance genes (ampR and tetR) to select recombinants from non-recombinants.
                         - **Chamber restriction sites**: BamHI, EcoRI, HindIII, SalI.
                    """.trimIndent(),
                    handDrawnSketchType = SketchType.PCR_STEP
                ),
                TopicNotes(
                    id = "c4_t2",
                    title = "Polymerase Chain Reaction & PCR Steps",
                    contentMarkdown = """
                    ## Polymerase Chain Reaction (PCR)
                    Envisioned by **Kary Mullis (1985)** to multiply a target gene billion-fold *in vitro*.
                    
                    ## Three Fundamental Steps of PCR:
                    
                    1. **Denaturation (94°C)**:
                       - High temp breaks the hydrogen bonds in double stranded DNA template, splitting it into two single-stranded templates.
                       
                    2. **Annealing (50°C - 60°C)**:
                       - Temperature lowered to allow two synthetic **oligonucleotide primers** to bind to complementary ends on the single strands.
                       
                    3. **Extension (72°C)**:
                       - **Taq Polymerase** synthesizes new strands by adding nucleotides dNTPs in 5' to 3' direction.
                       - **Note**: Taq polymerase is isolated from thermophilic bacterium **Thermus aquaticus**; remains completely stable & active at high temperatures.
                    """.trimIndent()
                ),
                TopicNotes(
                    id = "c4_t3",
                    title = "Gel Electrophoresis & Processing",
                    contentMarkdown = """
                    ## Agarose Gel Electrophoresis
                    Technique to segregate DNA segments cleaved by restriction enzymes.
                    
                    * **Principle**: DNA is **negatively charged**, so fragments migrate towards the positive **anode** through an electrical field.
                    * **Sieving Effect**: Agarose gel behaves as a sieve. Small fragments travel **farthest** towards anode; large ones remain closer to wells.
                    * **Visualization**: DNA bands are stained with **Ethidium Bromide (EtBr)** and visualized under **UV light**. Appears as bright orange bands!
                    * **Elution**: The physical cutting out and extraction of DNA bands from the gel matrix.
                    """.trimIndent()
                )
            ),
            quizQuestions = listOf(
                Question(
                    id = "c4_q1",
                    questionText = "Which heat-stable DNA polymerase is used in PCR, and from which bacterium is it isolated?",
                    options = listOf(
                        "DNA Polymerase I from E. coli",
                        "Taq Polymerase from Thermus aquaticus",
                        "Vent Polymerase from Thermococcus litoralis",
                        "RNA Polymerase from Thermus thermophilus"
                    ),
                    correctIndex = 1,
                    explanation = "Taq Polymerase is isolated from the hot-spring thermophilic bacterium Thermus aquaticus. Its unique heat tolerance allows it to remain fully active during Denaturation (94°C)."
                ),
                Question(
                    id = "c4_q2",
                    questionText = "What is the correct logical order of the three steps involved in a single PCR cycle?",
                    options = listOf(
                        "Annealing -> Extension -> Denaturation",
                        "Denaturation -> Annealing -> Extension",
                        "Denaturation -> Extension -> Annealing",
                        "Extension -> Annealing -> Denaturation"
                    ),
                    correctIndex = 1,
                    explanation = "First is Denaturation (94°C, splits templates), then Annealing (54°C, primers bind), and finally Extension (72°C, Taq Polymerase synthesizes DNA)."
                ),
                Question(
                    id = "c4_q3",
                    questionText = "Toward which terminal does DNA migrate in Gel Electrophoresis, and because of what charge?",
                    options = listOf(
                        "Positively charged Cathode, due to negative charges",
                        "Negatively charged Anode, due to positive charges",
                        "Positively charged Anode, due to negative phosphate charges",
                        "Neutral terminal, due to no net charge"
                    ),
                    correctIndex = 2,
                    explanation = "DNA is negatively charged (because of phosphate groups) and migrates towards the positively charged terminal (Anode). Smaller fragments navigate faster through agarose."
                ),
                Question(
                    id = "c4_q4",
                    questionText = "What stain is used to visualize DNA bands on Agarose gel under UV radiation, and what color matches?",
                    options = listOf(
                        "Aniline blue, yielding deep navy bands",
                        "Ethidium Bromide, yielding bright orange bands",
                        "Acridine orange, yielding neon green bands",
                        "Methylene blue, yielding black bands"
                    ),
                    correctIndex = 1,
                    explanation = "Staining agarose gel with Ethidium Bromide and exposing it to UV light renders separated DNA bands bright fluorescent orange."
                ),
                Question(
                    id = "c4_q5",
                    questionText = "What palindrome sequence is recognized by the restriction endonuclease EcoRI?",
                    options = listOf("5'-GGCC-3'", "5'-GAATTC-3'", "5'-AAGCTT-3'", "5'-GATATC-3'"),
                    correctIndex = 1,
                    explanation = "EcoRI specifically recognizes the palindromic hexanucleotide sequence 5'-GAATTC-3' (and 3'-CTTAAG-5'), cutting between G and A on both strands."
                )
            ),
            diagram = DiagramInfo(
                id = "diag_pcr",
                title = "Interactive PCR Cycles Dashboard",
                description = "Navigate through 3-step thermal cycling of PCR simulation interactively.",
                mainConcept = "PCR multiplies DNA sequences via successive heat denaturation, primer annealing, and Taq enzyme elongation.",
                hotspots = listOf(
                    Hotspot("h_pcr_template", 0.30f, 0.28f, "Double Stranded Template", "The sample DNA containing the target region of interest to be amplified exponentially in the PCR reaction tube."),
                    Hotspot("h_pcr_denat", 0.50f, 0.20f, "Step 1: Denaturation (94°C)", "High heat is introduced to sever the weak hydrogen bonds connecting bases, splitting dsDNA into two single-stranded templates."),
                    Hotspot("h_pcr_anneal", 0.50f, 0.50f, "Step 2: Annealing (54°C)", "Cooler temperatures enable two synthetic ssDNA primers to hybridize specifically to complementary flanking target sequences."),
                    Hotspot("h_pcr_ext", 0.50f, 0.82f, "Step 3: Extension (72°C)", "Taq Polymerase coordinates nucleotides dNTPs starting from primers, synthesizing fresh new strands continuously."),
                    Hotspot("h_taq", 0.65f, 0.76f, "Taq Polymerase Enzyme", "Isolated from thermophilic Thermus aquaticus bacteria. It retains robust structural stability during boiling cycles.")
                )
            )
        ),
        Chapter(
            id = "chapter_5",
            title = "Human Health and Diseases / Immunity",
            category = "Health & Immunology",
            summary = "Learn about active/passive immunity, antibody structural features, immunoglobulins, and lymphoid organs.",
            topics = listOf(
                TopicNotes(
                    id = "c5_t1",
                    title = "Types of Immunity & Organs",
                    contentMarkdown = """
                    ## What is Immunity?
                    The ability of an organism to resist and fight infections, managed by the Immune System.
                    
                    ## 1. Innate Immunity (Non-specific, present since birth):
                    * **Physical Barriers**: Skin, mucus coating of respiratory tracts.
                    * **Physiological Barriers**: Acid in stomach, saliva in mouth, tears in eyes.
                    * **Cellular Barriers**: WBCs like PMNL-neutrophils, Monocytes, Natural Killer cells.
                    * **Cytokine Barriers**: **Interferons** (proteins secreted by virus-infected cells to protect healthy neighboring cells).
                    
                    ## 2. Acquired Immunity (Pathogen-specific, memory-based):
                    * Controlled by B-Lymphocytes (Humoral immunity; synthesize Antibody strings) and T-Lymphocytes (Cell-mediated immunity: CMI).
                    
                    ## Lymphoid Organs:
                    * **Primary**: Bone marrow and Thymus (where lymphocytes mature and differentiate).
                    * **Secondary**: Spleen, lymph nodes, tonsils, Peyer's patches, and MALT (Mucosal-Associated Lymphoid Tissue - makes up 50% of human lymphoid tissue). Locations of antigen action.
                    """.trimIndent(),
                    handDrawnSketchType = SketchType.ANTIBODY_Y
                ),
                TopicNotes(
                    id = "c5_t2",
                    title = "Antibody (Y-shaped) Structure",
                    contentMarkdown = """
                    ## Antibody / Immunoglobulin (Ig) Structure
                    * Antibodies are glycoproteins constructed in a distinct Y-shape.
                    * Consists of **four polypeptide chains**:
                      - **Two Light (L) Chains** (low molecular weight).
                      - **Two Heavy (H) Chains** (high molecular weight).
                      - Represented chemically as **H2L2**.
                    
                    ## Anatomy:
                    * **Antigen-Binding Site**: Located at the tips of the 'Y' (Variable region is unique to target specific antigen epitope). Also called **Paratope**.
                    * **Disulfide Bonds**: Covalent sulfur-sulfur linkages that staple and hold the Heavy and Light chains together.
                      - Exist as inter-chain and intra-chain disulfide linkages.
                    * **Types of Antibodies**: IgA (abundant in Colostrum milk), IgG (crosses placenta), IgM, IgE (triggers allergies), IgD.
                    """.trimIndent()
                ),
                TopicNotes(
                    id = "c5_t3",
                    title = "Active, Passive & Allergies",
                    contentMarkdown = """
                    ## Active vs Passive Immunity
                    
                    1. **Active Immunity**:
                       - Host's own body manufactures antibodies in response to antigen exposure.
                       - Slow but long-lasting. Induced by vaccination (weakened pathogen injected).
                       
                    2. **Passive Immunity**:
                       - Readymade antibodies are directly introduced into the body.
                       - Instant protective action!
                       - *Examples*:
                         - **Colostrum**: Yellowish milk secreted by mother in initial lactation, rich in **IgA** antibody to guard infant.
                         - **Placenta**: **IgG** crossing the placenta to protect fetus.
                         - **Tetanus Antitoxin**: Readymade IgG antibodies injected on cuts/rust injuries.
                         
                    ## Allergies & Autoimmunity
                    * **Allergy**: Exaggerated immune response to benign antigens (Pollen, dust, mite etc.) overseen by **IgE** antibodies and histamine release from Mast Cells.
                    * **Autoimmunity**: Immune system attacks body's own healthy self-cells due to genetic errors (e.g. Rheumatoid Arthritis).
                    """.trimIndent()
                )
            ),
            quizQuestions = listOf(
                Question(
                    id = "c5_q1",
                    questionText = "Which antibody is highly concentrated in initial motherly breast milk - Colostrum, providing passive immunity to infants?",
                    options = listOf("IgG", "IgA", "IgE", "IgM"),
                    correctIndex = 1,
                    explanation = "Colostrum contains highly abundant IgA antibodies that provide essential passive immunity, shielding the newborn's gastromucosa from initial pathogens."
                ),
                Question(
                    id = "c5_q2",
                    questionText = "How is the polypeptide chain configuration of an antibody represented chemically?",
                    options = listOf("H1L1", "H2L2", "H4L4", "H2L1"),
                    correctIndex = 1,
                    explanation = "An antibody consists of 4 peptide strands: two identical heavy (H) chains and two identical light (L) chains, denoted as H2L2."
                ),
                Question(
                    id = "c5_q3",
                    questionText = "Which antiviral proteins are produced by virus-infected cells to shield unaffected neighboring cells?",
                    options = listOf("Histamines", "Interferons", "Colostrums", "Antigens"),
                    correctIndex = 1,
                    explanation = "Interferons are special defense cytokines synthesized by virus-attacked cell units. They diffuse to trigger antiviral status in surrounding uninfected cells."
                ),
                Question(
                    id = "c5_q4",
                    questionText = "What immunoglobulin type is responsible for triggering allergic responses like sneezing, rashes, and asthma?",
                    options = listOf("IgG", "IgD", "IgM", "IgE"),
                    correctIndex = 3,
                    explanation = "IgE antibodies are synthesized during allergies, stimulating Mast cells to discharge inflammatory chemicals like Histamine and Serotonin."
                ),
                Question(
                    id = "c5_q5",
                    questionText = "What percentage of the lymphoid tissue in the human body is formed by Mucosal-Associated Lymphoid Tissue (MALT)?",
                    options = listOf("10%", "30%", "50%", "70%"),
                    correctIndex = 2,
                    explanation = "MALT is scattered lining the major respiratory, digestive, and urogenital tracts, comprising approximately 50% of human lymphoid tissue."
                )
            ),
            diagram = DiagramInfo(
                id = "diag_antibody",
                title = "Interactive Antibody structure",
                description = "Click on the structural zones of a typical immunoglobin Y-shape profile to read notes.",
                mainConcept = "The Y-shaped IgG molecule comprises four peptide lines bound securely via covalent disulfide bridges.",
                hotspots = listOf(
                    Hotspot("h_antigen_site", 0.50f, 0.16f, "Antigen Binding Site (Paratope)", "Comprising amino-terminal variable branches of both heavy & light strands forming pockets matching specific antigen keys."),
                    Hotspot("h_light_chain", 0.70f, 0.32f, "Light Chain (L Chain)", "Outer smaller polypeptide strands (~220 amino acids). Alternates customizable variable and stable domains."),
                    Hotspot("h_heavy_chain", 0.40f, 0.42f, "Heavy Chain (H Chain)", "Two long central structural strands (~440 amino acids) forming the trunk and inner branches of the Y protein."),
                    Hotspot("h_disulf_bond", 0.53f, 0.40f, "Disulfide Bridges (-S-S-)", "Strong covalent bonds connecting sulfur residues of cysteine amino acids, anchoring the heavy-light and heavy-heavy chains together."),
                    Hotspot("h_hinge", 0.50f, 0.55f, "Flexible Hinge Zone", "A proline-rich segment linking heavy chains that gives them rotational flexibility to attach to variable-placed antigen targets.")
                )
            )
        )
    )

    fun getChapterById(id: String): Chapter? = chapters.find { it.id == id }
}
