package com.example.infoquest.data

class QuizRepository {
    
    fun getAllQuizzes(): List<Quiz> {
        return listOf(
            createDailyQuiz(),
            createScienceQuiz(),
            createHistoryQuiz(),
            createTechnologyQuiz(),
            createNatureQuiz()
        )
    }
    
    fun getQuizById(id: String): Quiz? {
        return getAllQuizzes().find { it.id == id }
    }
    
    fun getQuizzesByCategory(category: String): List<Quiz> {
        return getAllQuizzes().filter { it.category.equals(category, ignoreCase = true) }
    }
    
    fun getDailyQuiz(): Quiz {
        return createDailyQuiz()
    }
    
    private fun createDailyQuiz(): Quiz {
        return Quiz(
            id = "daily_quiz",
            title = "Daily Quiz",
            description = "Test your knowledge with today's featured questions",
            category = "Mixed",
            difficulty = "Medium",
            estimatedTime = "5 min",
            questions = listOf(
                Question(
                    id = "q1",
                    question = "What is a black hole?",
                    options = listOf(
                        "A star that appears black",
                        "A region of spacetime where gravity is so strong that nothing can escape",
                        "A hole in the ozone layer",
                        "A theoretical concept with no evidence"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "A black hole is a region of spacetime where gravity is so strong that nothing—no particles or even electromagnetic radiation such as light—can escape from it.",
                    hint = "Think about the extreme gravitational effects in space"
                ),
                Question(
                    id = "q2",
                    question = "Which planet is known as the Red Planet?",
                    options = listOf(
                        "Venus",
                        "Jupiter",
                        "Mars",
                        "Saturn"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "Mars is called the Red Planet because of its reddish appearance, which comes from iron oxide (rust) on its surface.",
                    hint = "This planet is the fourth from the Sun"
                ),
                Question(
                    id = "q3",
                    question = "What is the largest mammal in the world?",
                    options = listOf(
                        "African Elephant",
                        "Blue Whale",
                        "Giraffe",
                        "Hippopotamus"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The blue whale is the largest animal known to have ever lived on Earth, reaching lengths of up to 100 feet.",
                    hint = "This mammal lives in the ocean"
                ),
                Question(
                    id = "q4",
                    question = "Who painted the Mona Lisa?",
                    options = listOf(
                        "Vincent van Gogh",
                        "Pablo Picasso",
                        "Leonardo da Vinci",
                        "Michelangelo"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "The Mona Lisa was painted by Leonardo da Vinci between 1503 and 1519.",
                    hint = "This artist was also known for his inventions and scientific studies"
                ),
                Question(
                    id = "q5",
                    question = "What is the chemical symbol for gold?",
                    options = listOf(
                        "Go",
                        "Gd",
                        "Au",
                        "Ag"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "The chemical symbol for gold is Au, which comes from the Latin word 'aurum' meaning gold.",
                    hint = "Think about the Latin origin of the word"
                )
            )
        )
    }
    
    private fun createScienceQuiz(): Quiz {
        return Quiz(
            id = "science_quiz",
            title = "Science Mysteries",
            description = "Explore the wonders of physics, chemistry, and biology",
            category = "Science",
            difficulty = "Hard",
            estimatedTime = "8 min",
            questions = listOf(
                Question(
                    id = "sq1",
                    question = "What is the speed of light in vacuum?",
                    options = listOf(
                        "299,792,458 m/s",
                        "300,000,000 m/s",
                        "299,000,000 m/s",
                        "301,000,000 m/s"
                    ),
                    correctAnswerIndex = 0,
                    explanation = "The speed of light in vacuum is exactly 299,792,458 meters per second."
                ),
                Question(
                    id = "sq2",
                    question = "What is the powerhouse of the cell?",
                    options = listOf(
                        "Nucleus",
                        "Mitochondria",
                        "Ribosome",
                        "Endoplasmic Reticulum"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Mitochondria are known as the powerhouse of the cell because they produce ATP, the energy currency of cells."
                )
            )
        )
    }
    
    private fun createHistoryQuiz(): Quiz {
        return Quiz(
            id = "history_quiz",
            title = "Ancient Civilizations",
            description = "Journey through time and explore ancient cultures",
            category = "History",
            difficulty = "Medium",
            estimatedTime = "6 min",
            questions = listOf(
                Question(
                    id = "hq1",
                    question = "Which ancient wonder of the world was located in Alexandria?",
                    options = listOf(
                        "Hanging Gardens",
                        "Lighthouse of Alexandria",
                        "Colossus of Rhodes",
                        "Statue of Zeus"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "The Lighthouse of Alexandria was one of the Seven Wonders of the Ancient World."
                )
            )
        )
    }
    
    private fun createTechnologyQuiz(): Quiz {
        return Quiz(
            id = "tech_quiz",
            title = "Digital Revolution",
            description = "Test your knowledge of modern technology",
            category = "Technology",
            difficulty = "Medium",
            estimatedTime = "7 min",
            questions = listOf(
                Question(
                    id = "tq1",
                    question = "What does CPU stand for?",
                    options = listOf(
                        "Computer Processing Unit",
                        "Central Processing Unit",
                        "Core Processing Unit",
                        "Central Program Unit"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "CPU stands for Central Processing Unit, the main component that executes instructions in a computer."
                )
            )
        )
    }
    
    private fun createNatureQuiz(): Quiz {
        return Quiz(
            id = "nature_quiz",
            title = "Wildlife Wonders",
            description = "Discover amazing facts about animals and plants",
            category = "Nature",
            difficulty = "Easy",
            estimatedTime = "4 min",
            questions = listOf(
                Question(
                    id = "nq1",
                    question = "How many hearts does an octopus have?",
                    options = listOf(
                        "1",
                        "2",
                        "3",
                        "4"
                    ),
                    correctAnswerIndex = 2,
                    explanation = "An octopus has three hearts: two pump blood to the gills, and one pumps blood to the rest of the body."
                )
            )
        )
    }
}
