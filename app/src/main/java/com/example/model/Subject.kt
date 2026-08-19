package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.*

enum class SubjectCategory(val displayName: String) {
    STEM("STEM & Math"),
    SCIENCES("Natural Sciences"),
    TECH("Technology & Computing"),
    HUMANITIES("Language & Humanities")
}

data class Subject(
    val id: String,
    val name: String,
    val category: SubjectCategory,
    val description: String,
    val iconName: String,
    val color: Color,
    val keyTopics: List<String>,
    val quickFormulasOrKeynotes: List<String>,
    val studyTip: String
)

object SubjectsData {
    val allSubjects = listOf(
        Subject(
            id = "math",
            name = "Mathematics",
            category = SubjectCategory.STEM,
            description = "The universal language of numbers, algebra, geometry, trigonometry, and analytical logic.",
            iconName = "Functions",
            color = SubjectMath,
            keyTopics = listOf(
                "Algebraic Equations & Factoring",
                "Trigonometric Functions & Unit Circle",
                "Geometry (Area, Volume, Proofs)",
                "Probability & Statistics",
                "Matrices & Vectors"
            ),
            quickFormulasOrKeynotes = listOf(
                "Quadratic formula: x = (-b ± √(b² - 4ac)) / 2a",
                "Pythagorean theorem: a² + b² = c²",
                "Euler's identity: e^(iπ) + 1 = 0",
                "Area of circle: A = πr²"
            ),
            studyTip = "Practice active problem solving by doing 5 varied exercises every day rather than just reading steps."
        ),
        Subject(
            id = "calculus",
            name = "Calculus",
            category = SubjectCategory.STEM,
            description = "The mathematical study of continuous change, limits, derivatives, and integrals.",
            iconName = "Timeline",
            color = SubjectCalculus,
            keyTopics = listOf(
                "Limits & Continuity",
                "Derivatives & Product/Chain Rules",
                "Applications of Differentiation (Optima/Rates)",
                "Definite & Indefinite Integrals",
                "Fundamental Theorem of Calculus"
            ),
            quickFormulasOrKeynotes = listOf(
                "Power rule: d/dx[x^n] = n·x^(n-1)",
                "Chain rule: d/dx[f(g(x))] = f'(g(x)) · g'(x)",
                "Integration power: ∫ x^n dx = (x^(n+1))/(n+1) + C",
                "Derivative of e^x is e^x"
            ),
            studyTip = "Visualize functions geometrically before attempting algebraic manipulation."
        ),
        Subject(
            id = "physics",
            name = "Physics",
            category = SubjectCategory.STEM,
            description = "Exploration of matter, motion, energy, forces, thermodynamics, and electromagnetic waves.",
            iconName = "Bolt",
            color = SubjectPhysics,
            keyTopics = listOf(
                "Kinematics & Newton's Laws of Motion",
                "Work, Energy & Momentum Conservation",
                "Thermodynamics & Heat Transfer",
                "Electromagnetism & Circuits",
                "Optics & Wave Motion"
            ),
            quickFormulasOrKeynotes = listOf(
                "Newton's 2nd Law: F = m · a",
                "Kinetic Energy: KE = ½ m v²",
                "Ohm's Law: V = I · R",
                "Work: W = F · d · cos(θ)"
            ),
            studyTip = "Always draw free-body diagrams to resolve forces before writing kinematic equations."
        ),
        Subject(
            id = "science",
            name = "General Science",
            category = SubjectCategory.SCIENCES,
            description = "Fundamental principles of empirical inquiry, astronomy, earth sciences, and natural phenomena.",
            iconName = "Science",
            color = SubjectScience,
            keyTopics = listOf(
                "The Scientific Method & Hypotheses",
                "Earth Systems & Plate Tectonics",
                "Atmosphere & Weather Patterns",
                "Solar System & Space Exploration",
                "Energy Transfer in Ecosystems"
            ),
            quickFormulasOrKeynotes = listOf(
                "Density: ρ = mass / volume",
                "Speed of Light: c ≈ 3.0 × 10⁸ m/s",
                "Photosynthesis: 6CO₂ + 6H₂O + Light → C₆H₁₂O₆ + 6O₂",
                "States of matter: Solid, Liquid, Gas, Plasma"
            ),
            studyTip = "Connect concepts to real-world everyday observations to reinforce retention."
        ),
        Subject(
            id = "biology",
            name = "Biology",
            category = SubjectCategory.SCIENCES,
            description = "The study of living organisms, cellular machinery, genetics, evolution, and human anatomy.",
            iconName = "Spa",
            color = SubjectBiology,
            keyTopics = listOf(
                "Cell Structure & Organelles (Mitochondria, Nucleus)",
                "DNA, RNA & Protein Synthesis",
                "Genetics & Mendelian Inheritance",
                "Ecology & Food Webs",
                "Human Organ Systems"
            ),
            quickFormulasOrKeynotes = listOf(
                "Mitochondria: 'Powerhouse of the cell' (ATP production)",
                "DNA Bases: Adenine pairs with Thymine, Cytosine with Guanine",
                "Central Dogma: DNA → RNA → Protein",
                "Aerobic respiration: C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O + 36-38 ATP"
            ),
            studyTip = "Draw and label biological diagrams from memory to cement morphological knowledge."
        ),
        Subject(
            id = "chemistry",
            name = "Chemistry",
            category = SubjectCategory.SCIENCES,
            description = "The composition, structure, properties, and reactions of substances and matter.",
            iconName = "Biotech",
            color = SubjectChemistry,
            keyTopics = listOf(
                "Atomic Structure & Periodic Trends",
                "Chemical Bonding (Ionic, Covalent, Metallic)",
                "Stoichiometry & Balancing Reactions",
                "Acids, Bases & pH Calculations",
                "Organic Functional Groups"
            ),
            quickFormulasOrKeynotes = listOf(
                "Ideal Gas Law: PV = nRT",
                "Molarity: M = moles of solute / liters of solution",
                "pH definition: pH = -log[H⁺]",
                "Avogadro's Number: 6.022 × 10²³ particles/mol"
            ),
            studyTip = "Master dimensional analysis for effortless unit conversions and stoichiometry."
        ),
        Subject(
            id = "english",
            name = "English & Literature",
            category = SubjectCategory.HUMANITIES,
            description = "Grammar precision, vocabulary mastery, critical essay analysis, and literary devices.",
            iconName = "MenuBook",
            color = SubjectEnglish,
            keyTopics = listOf(
                "Grammar & Sentence Structures",
                "Essay Writing & Thesis Formulation",
                "Literary Devices (Metaphor, Irony, Symbolism)",
                "Reading Comprehension & Analysis",
                "Vocabulary & Etymology"
            ),
            quickFormulasOrKeynotes = listOf(
                "Active vs Passive Voice: Active is stronger and more concise.",
                "PEEL Essay Structure: Point, Evidence, Explanation, Link.",
                "Alliteration: Repetition of initial consonant sounds.",
                "Oxymoron: Juxtaposition of opposing words (e.g., 'deafening silence')."
            ),
            studyTip = "Read actively by summarizing each chapter in one concise sentence immediately after reading."
        ),
        Subject(
            id = "computer",
            name = "Computer Studies",
            category = SubjectCategory.TECH,
            description = "Algorithms, programming logic, data structures, databases, and computer networks.",
            iconName = "Computer",
            color = SubjectComputer,
            keyTopics = listOf(
                "Programming Basics (Variables, Loops, Functions)",
                "Data Structures (Arrays, Lists, Maps, Trees)",
                "Algorithms & Big O Notation",
                "Computer Hardware & Operating Systems",
                "Cybersecurity & Web Technologies"
            ),
            quickFormulasOrKeynotes = listOf(
                "Binary numbers: Base-2 representation (0 and 1)",
                "Time Complexity: O(1) < O(log n) < O(n) < O(n²)",
                "TCP/IP: Foundation protocols of the Internet",
                "Boolean Logic: AND, OR, NOT gates"
            ),
            studyTip = "Write out code logic on paper or pseudo-code before typing into an IDE."
        ),
        Subject(
            id = "history",
            name = "History",
            category = SubjectCategory.HUMANITIES,
            description = "Chronicles of human civilizations, geopolitical turning points, and social movements.",
            iconName = "AccountBalance",
            color = SubjectHistory,
            keyTopics = listOf(
                "Ancient Civilizations (Mesopotamia, Egypt, Greece, Rome)",
                "The Renaissance & Scientific Revolution",
                "World War I & World War II",
                "The Industrial Revolution",
                "Modern Global Geopolitics"
            ),
            quickFormulasOrKeynotes = listOf(
                "Magna Carta: Signed in 1215, foundational legal document.",
                "Fall of Constantinople: 1453 CE, marked end of Byzantine Empire.",
                "United Nations founded: 1945 following WWII.",
                "Historiography: The study of historical methods and interpretations."
            ),
            studyTip = "Use cause-and-effect mind maps to understand why historical events occurred."
        ),
        Subject(
            id = "geography",
            name = "Geography",
            category = SubjectCategory.HUMANITIES,
            description = "Physical landscapes, climate mechanisms, population demographics, and cartography.",
            iconName = "Public",
            color = SubjectGeography,
            keyTopics = listOf(
                "Physical Geography & Landforms",
                "Atmospheric Circulation & Climate Zones",
                "Human Migration & Urbanization",
                "GIS & Map Projections",
                "Natural Resource Management"
            ),
            quickFormulasOrKeynotes = listOf(
                "Prime Meridian: 0° Longitude passing through Greenwich, England.",
                "Equator: 0° Latitude dividing Northern and Southern Hemispheres.",
                "Ring of Fire: Major tectonic basin with 75% of world's volcanoes.",
                "Scale Ratio: 1:50,000 means 1 cm on map = 500m on ground."
            ),
            studyTip = "Practice blank map identification weekly to lock in geopolitical boundaries."
        )
    )
}
