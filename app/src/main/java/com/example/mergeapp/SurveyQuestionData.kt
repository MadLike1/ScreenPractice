package com.example.mergeapp

data class Question(
    val title: String,
    val answers: List<Answer>
)

data class Answer(
    val header: String,
    val description: String
)

object SurveyQuestionData {
    val questions = listOf(
        Question(
            title = "What is your primary goal for practicing cold therapy?",
            answers = listOf(
                Answer(
                    header = "Physical Recovery",
                    description = "I want to reduce muscle soreness and inflammation after workouts."
                ),
                Answer(
                    header = "Mental Resilience",
                    description = "I am looking to improve my stress tolerance and discipline."
                ),
                Answer(
                    header = "Metabolic Health",
                    description = "I am interested in brown fat activation and boosting my metabolism."
                ),
                Answer(
                    header = "General Wellness",
                    description = "I want to improve my sleep quality and immune system function."
                )
            )
        ),
        Question(
            title = "What is your experience in cold therapy?",
            answers = listOf(
                Answer(
                    header = "Minimal Experience",
                    description = "I have never taken more than five ice baths."
                ),
                Answer(
                    header = "Some experience",
                    description = "I have taken more than five of them, but I don't have a consistent weekly practice."
                ),
                Answer(
                    header = "Experienced",
                    description = "In the last year, I have consistently taken at least one ice bath a week."
                )
            )
        ),
        Question(
            title = "What is your typical target water temperature?",
            answers = listOf(
                Answer(
                    header = "Cool",
                    description = "Between 12°C and 15°C (54°F - 59°F)."
                ),
                Answer(
                    header = "Cold",
                    description = "Between 5°C and 11°C (41°F - 52°F)."
                ),
                Answer(
                    header = "Freezing",
                    description = "Below 5°C (41°F) with visible ice."
                )
            )
        ),
        Question(
            title = "How long do you usually stay submerged?",
            answers = listOf(
                Answer(
                    header = "Short Burst",
                    description = "Less than 2 minutes."
                ),
                Answer(
                    header = "Standard Session",
                    description = "Between 2 and 5 minutes."
                ),
                Answer(
                    header = "Extended Exposure",
                    description = "More than 5 minutes."
                )
            )
        ),
        Question(
            title = "Where do you most frequently perform your cold therapy?",
            answers = listOf(
                Answer(
                    header = "At-home setup",
                    description = "I use a dedicated cold plunge tank or a chest freezer."
                ),
                Answer(
                    header = "Natural bodies of water",
                    description = "I go to local lakes, rivers, or the ocean."
                ),
                Answer(
                    header = "Professional facility",
                    description = "I visit a gym, spa, or recovery center."
                ),
                Answer(
                    header = "Improvised",
                    description = "I use a standard bathtub with bags of ice or cold showers."
                )
            )
        )
    )
}