package com.example.model

enum class QuestionType(val label: String) {
    MULTIPLE_CHOICE("Multiple Choice"),
    IDENTIFICATION("Identification"),
    SOLVING("Solving / Numeration")
}

data class QuizQuestion(
    val id: Int,
    val subjectId: String,
    val subjectName: String,
    val type: QuestionType,
    val question: String,
    val options: List<String>,
    val correctOptionIndex: Int, // index in options
    val correctAnswer: String,
    val explanation: String,
    val hint: String
)

object QuizRepository {
    val sampleQuestions = listOf(
        // Mathematics - Solving / Numeration
        QuizQuestion(
            id = 1,
            subjectId = "math",
            subjectName = "Mathematics",
            type = QuestionType.SOLVING,
            question = "Solve for x in the equation: 2x + 7 = 19",
            options = listOf("x = 5", "x = 6", "x = 7", "x = 8"),
            correctOptionIndex = 1,
            correctAnswer = "x = 6",
            explanation = "Subtract 7 from both sides: 2x = 12. Divide both sides by 2: x = 6.",
            hint = "Isolate the variable term first by subtracting 7."
        ),
        QuizQuestion(
            id = 2,
            subjectId = "math",
            subjectName = "Mathematics",
            type = QuestionType.SOLVING,
            question = "What is the hypotenuse of a right triangle with legs of length 3 and 4?",
            options = listOf("5", "6", "7", "8"),
            correctOptionIndex = 0,
            correctAnswer = "5",
            explanation = "By the Pythagorean Theorem: c² = 3² + 4² = 9 + 16 = 25. Thus c = √25 = 5.",
            hint = "Use a² + b² = c²."
        ),
        QuizQuestion(
            id = 3,
            subjectId = "math",
            subjectName = "Mathematics",
            type = QuestionType.MULTIPLE_CHOICE,
            question = "What is the value of sin(90°) in degrees?",
            options = listOf("0", "0.5", "1", "Undefined"),
            correctOptionIndex = 2,
            correctAnswer = "1",
            explanation = "On the unit circle, at 90° (π/2 radians), the y-coordinate is 1, so sin(90°) = 1.",
            hint = "Think of the y-value at the top of the unit circle."
        ),

        // Calculus - Solving
        QuizQuestion(
            id = 4,
            subjectId = "calculus",
            subjectName = "Calculus",
            type = QuestionType.SOLVING,
            question = "Find the derivative of f(x) = 3x³ - 5x + 7 with respect to x.",
            options = listOf("9x² - 5", "9x³ - 5", "6x² - 5x", "3x² - 5"),
            correctOptionIndex = 0,
            correctAnswer = "9x² - 5",
            explanation = "Using the power rule: d/dx[3x³] = 9x², d/dx[-5x] = -5, and d/dx[7] = 0. Result: 9x² - 5.",
            hint = "Apply d/dx[x^n] = n*x^(n-1) to each term."
        ),
        QuizQuestion(
            id = 5,
            subjectId = "calculus",
            subjectName = "Calculus",
            type = QuestionType.MULTIPLE_CHOICE,
            question = "What is the definite integral ∫ from 0 to 2 of 2x dx?",
            options = listOf("2", "4", "6", "8"),
            correctOptionIndex = 1,
            correctAnswer = "4",
            explanation = "The antiderivative of 2x is x². Evaluating from 0 to 2 gives 2² - 0² = 4.",
            hint = "Find the antiderivative and calculate F(2) - F(0)."
        ),

        // Physics - Solving & Identification
        QuizQuestion(
            id = 6,
            subjectId = "physics",
            subjectName = "Physics",
            type = QuestionType.SOLVING,
            question = "A 5 kg mass accelerates at 3 m/s². What is the net force acting on the object?",
            options = listOf("10 N", "12 N", "15 N", "18 N"),
            correctOptionIndex = 2,
            correctAnswer = "15 N",
            explanation = "By Newton's 2nd law of motion, F = m × a = 5 kg × 3 m/s² = 15 Newtons.",
            hint = "Recall the formula Force = mass × acceleration."
        ),
        QuizQuestion(
            id = 7,
            subjectId = "physics",
            subjectName = "Physics",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the SI unit used to measure electrical resistance.",
            options = listOf("Volt", "Ampere", "Ohm", "Watt"),
            correctOptionIndex = 2,
            correctAnswer = "Ohm",
            explanation = "The Ohm (Ω) is the SI derived unit of electrical resistance, named after Georg Ohm.",
            hint = "Symbolized by the Greek uppercase Omega (Ω)."
        ),

        // General Science - Multiple Choice & Identification
        QuizQuestion(
            id = 8,
            subjectId = "science",
            subjectName = "General Science",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the closest planet to the Sun in our Solar System.",
            options = listOf("Venus", "Mercury", "Mars", "Earth"),
            correctOptionIndex = 1,
            correctAnswer = "Mercury",
            explanation = "Mercury is the smallest and innermost planet in the Solar System.",
            hint = "It orbits the Sun every 88 Earth days."
        ),
        QuizQuestion(
            id = 9,
            subjectId = "science",
            subjectName = "General Science",
            type = QuestionType.MULTIPLE_CHOICE,
            question = "Which gas makes up approximately 78% of Earth's atmosphere?",
            options = listOf("Oxygen", "Carbon Dioxide", "Nitrogen", "Argon"),
            correctOptionIndex = 2,
            correctAnswer = "Nitrogen",
            explanation = "Nitrogen (N₂) forms about 78% of dry atmosphere, while oxygen makes up about 21%.",
            hint = "It is an inert diatomic molecule essential for fertilizers."
        ),

        // Biology - Identification
        QuizQuestion(
            id = 10,
            subjectId = "biology",
            subjectName = "Biology",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the organelle known as the 'powerhouse of the cell' for generating ATP.",
            options = listOf("Ribosome", "Mitochondria", "Golgi Apparatus", "Endoplasmic Reticulum"),
            correctOptionIndex = 1,
            correctAnswer = "Mitochondria",
            explanation = "Mitochondria convert nutrients into adenosine triphosphate (ATP) through cellular respiration.",
            hint = "Double-membraned organelle responsible for ATP synthesis."
        ),
        QuizQuestion(
            id = 11,
            subjectId = "biology",
            subjectName = "Biology",
            type = QuestionType.MULTIPLE_CHOICE,
            question = "In DNA base pairing, which nucleotide base pairs with Cytosine (C)?",
            options = listOf("Adenine (A)", "Thymine (T)", "Guanine (G)", "Uracil (U)"),
            correctOptionIndex = 2,
            correctAnswer = "Guanine (G)",
            explanation = "According to Chargaff's rules, Cytosine forms three hydrogen bonds with Guanine.",
            hint = "Remember: A pairs with T, and C pairs with G."
        ),

        // Chemistry - Solving & Identification
        QuizQuestion(
            id = 12,
            subjectId = "chemistry",
            subjectName = "Chemistry",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the chemical symbol for the element Gold on the periodic table.",
            options = listOf("Ag", "Au", "Fe", "Pb"),
            correctOptionIndex = 1,
            correctAnswer = "Au",
            explanation = "Gold's chemical symbol Au derives from its Latin name 'Aurum', meaning shining dawn.",
            hint = "Derived from the Latin word 'Aurum'."
        ),
        QuizQuestion(
            id = 13,
            subjectId = "chemistry",
            subjectName = "Chemistry",
            type = QuestionType.SOLVING,
            question = "What is the pH of a neutral aqueous solution at 25°C?",
            options = listOf("0", "5", "7", "14"),
            correctOptionIndex = 2,
            correctAnswer = "7",
            explanation = "A neutral solution has [H⁺] = 10⁻⁷ M, resulting in a pH = -log(10⁻⁷) = 7.",
            hint = "Pure water sits right in the exact middle of the 0-14 pH scale."
        ),

        // English - Identification & Multiple Choice
        QuizQuestion(
            id = 14,
            subjectId = "english",
            subjectName = "English & Literature",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the literary device: 'The classroom was a zoo during recess.'",
            options = listOf("Simile", "Metaphor", "Hyperbole", "Personification"),
            correctOptionIndex = 1,
            correctAnswer = "Metaphor",
            explanation = "A metaphor makes a direct comparison without using 'like' or 'as'.",
            hint = "Direct comparison without using connecting words like 'like' or 'as'."
        ),
        QuizQuestion(
            id = 15,
            subjectId = "english",
            subjectName = "English & Literature",
            type = QuestionType.MULTIPLE_CHOICE,
            question = "Choose the sentence that demonstrates correct subject-verb agreement:",
            options = listOf(
                "Neither the teacher nor the students was present.",
                "Either of the books is fine with me.",
                "A bouquet of yellow roses were delivered.",
                "The group of students are noisy."
            ),
            correctOptionIndex = 1,
            correctAnswer = "Either of the books is fine with me.",
            explanation = "'Either' is a singular pronoun and takes the singular verb 'is'.",
            hint = "'Either' functions as a singular subject."
        ),

        // Computer Studies - Identification & Solving
        QuizQuestion(
            id = 16,
            subjectId = "computer",
            subjectName = "Computer Studies",
            type = QuestionType.SOLVING,
            question = "Convert the binary number 1011₂ to decimal (Base 10):",
            options = listOf("9", "11", "13", "15"),
            correctOptionIndex = 1,
            correctAnswer = "11",
            explanation = "(1 × 2³) + (0 × 2²) + (1 × 2¹) + (1 × 2⁰) = 8 + 0 + 2 + 1 = 11.",
            hint = "Positions from right to left correspond to powers: 1, 2, 4, 8."
        ),
        QuizQuestion(
            id = 17,
            subjectId = "computer",
            subjectName = "Computer Studies",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the data structure that operates on a Last-In, First-Out (LIFO) principle.",
            options = listOf("Queue", "Stack", "Linked List", "Binary Search Tree"),
            correctOptionIndex = 1,
            correctAnswer = "Stack",
            explanation = "A Stack uses LIFO order (like a stack of plates: push adds to top, pop removes from top).",
            hint = "Think of undo operations or a stack of plates."
        ),

        // History - Multiple Choice
        QuizQuestion(
            id = 18,
            subjectId = "history",
            subjectName = "History",
            type = QuestionType.MULTIPLE_CHOICE,
            question = "In which year did the historic Magna Carta document get sealed in England?",
            options = listOf("1066", "1215", "1492", "1776"),
            correctOptionIndex = 1,
            correctAnswer = "1215",
            explanation = "King John of England granted the Magna Carta at Runnymede in June 1215.",
            hint = "Early 13th century document limiting the power of the monarch."
        ),

        // Geography - Identification
        QuizQuestion(
            id = 19,
            subjectId = "geography",
            subjectName = "Geography",
            type = QuestionType.IDENTIFICATION,
            question = "Identify the imaginary line located at 0° longitude running through Greenwich, England.",
            options = listOf("Equator", "Prime Meridian", "Tropic of Cancer", "International Date Line"),
            correctOptionIndex = 1,
            correctAnswer = "Prime Meridian",
            explanation = "The Prime Meridian is the reference line for 0° longitude, dividing Eastern and Western hemispheres.",
            hint = "The baseline for universal time zones (UTC/GMT)."
        )
    )
}
