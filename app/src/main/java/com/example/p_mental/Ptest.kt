package com.example.p_mental

import QuestionAdapter
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase

class Ptest : AppCompatActivity() {

    data class Disturbance(val title: String, val description: String)

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: QuestionAdapter
    private var questionList = ArrayList<Question>()
    private lateinit var auth: FirebaseAuth // Firebase Authentication instance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ptest)

        auth = Firebase.auth // Initialize Firebase Authentication instance

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val Backtohome = findViewById<Button>(R.id.backtohome)
        val Analysize = findViewById<Button>(R.id.startAnalysize)

        Backtohome.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
        }

        // Initialize question list
        questionList = ArrayList()
        // Add your questions to questionList here...
        addQuestions()

        adapter = QuestionAdapter(this, questionList)
        recyclerView.adapter = adapter

        Analysize.setOnClickListener {
            // Check if all questions have been answered
            val allQuestionsAnswered = questionList.all { question ->
                question.selectedOption != null
            }
            // dummy comment
            if (allQuestionsAnswered) {

                // Initialize counters for each group of questions
                val countGroup1 = countYesAnswers(1, 8)
                val countGroup2 = countYesAnswers(9, 16)
//                val countGroup3 = countYesAnswers(17, 24)
//                val countGroup4 = countYesAnswers(25, 32)
//                val countGroup5 = countYesAnswers(33, 40)
//                val countGroup6 = countYesAnswers(41, 48)
//                val countGroup7 = countYesAnswers(49, 56)
//                val countGroup8 = countYesAnswers(57, 64)
//                val countGroup9 = countYesAnswers(65, 72)
//                val countGroup10 = countYesAnswers(73, 80)
//                val countGroup11 = countYesAnswers(81, 88)
//                val countGroup12 = countYesAnswers(89, 96)
//                val countGroup13 = countYesAnswers(97, 104)
//                val countGroup14 = countYesAnswers(105, 112)
//                val countGroup15 = countYesAnswers(113, 120)


                // Check conditions for adding disturbances
                val currentUser = auth.currentUser
                currentUser?.let { user ->
                    val database = Firebase.database
                    val userDisturbancesRef =
                        database.getReference("users/${user.uid}/disturbances")

                    if (countGroup1 >= 4) {
                        addDisturbance(
                            "Paranoid Personality Disorder",
                            "is characterized by pervasive distrust and suspicion of others, often without evidence. Individuals with PPD are constantly vigilant for perceived threats and may interpret benign actions as hostile. They struggle to form close relationships due to their mistrust, and may be secretive, argumentative, or hostile. Treatment involves therapy to challenge paranoid beliefs and improve social skills.",
                            userDisturbancesRef
                        )
                    }
                    if (countGroup2 >= 4) {
                        addDisturbance(
                            "The Schizotypal Personality Disorder",
                            "is characterized by eccentric behavior and peculiar thoughts, beliefs, and perceptions. Individuals with this disorder may experience magical thinking, odd speech patterns, and social anxiety. They often have difficulty forming close relationships and may prefer solitary activities. Schizotypal Personality Disorder may also involve a distorted perception of reality and unusual beliefs that others find strange or eccentric. Treatment typically involves therapy to address social skills deficits and distorted thinking patterns.",
                            userDisturbancesRef
                        )
                    }
//                    if (countGroup3 >= 5) {
//                        addDisturbance(
//                            "The Schizotypal Personality Disorder",
//                            "is characterized by eccentric behavior and peculiar thoughts, beliefs, and perceptions. Individuals with this disorder may experience magical thinking, odd speech patterns, and social anxiety. They often have difficulty forming close relationships and may prefer solitary activities. Schizotypal Personality Disorder may also involve a distorted perception of reality and unusual beliefs that others find strange or eccentric. Treatment typically involves therapy to address social skills deficits and distorted thinking patterns.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup4 >= 3) {
//                        addDisturbance(
//                            "The Antisocial Personality Disorder",
//                            " characterized by a pervasive pattern of disregard for and violation of the rights of others. Individuals with this disorder may demonstrate a lack of empathy and remorse for their actions, and they often engage in behaviors that are deceitful, manipulative, and impulsive. They may have a history of legal difficulties and disregard for societal norms and rules. Additionally, they may display aggressive and antisocial behavior, such as aggression towards others, irresponsibility, and a lack of regard for safety. Treatment for Antisocial Personality Disorder typically involves therapy aimed at addressing problematic behaviors and promoting positive social interactions and empathy.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup5 >= 5) {
//                        addDisturbance(
//                            "The Borderline Personality Disorder ",
//                            "characterized by a pattern of instability in interpersonal relationships, self-image, and emotions. Individuals with this disorder may experience intense and unstable relationships, with frequent fluctuations between idealization and devaluation of others. They often have an unstable self-image and may engage in impulsive behaviors, such as substance abuse, reckless driving, or self-harm. People with Borderline Personality Disorder may also struggle with intense mood swings, feelings of emptiness, and chronic feelings of loneliness or abandonment. Treatment typically involves therapy aimed at developing coping skills, improving emotional regulation, and building healthier relationships.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup6 >= 5) {
//                        addDisturbance(
//                            "The Histrionic Personality Disorder",
//                            "characterized by a pattern of excessive emotionality and attention-seeking behavior. Individuals with this disorder often crave attention and may go to great lengths to be the center of attention in social situations. They may display dramatic and exaggerated expressions of emotion, have a tendency to be suggestible, and may rapidly shift their emotions. People with Histrionic Personality Disorder may also use their physical appearance to draw attention to themselves and may be easily influenced by others. However, their relationships tend to be shallow and fleeting, as they may struggle with maintaining deep and meaningful connections. Treatment typically involves therapy aimed at addressing underlying insecurities and developing healthier coping mechanisms for seeking attention.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup7 >= 5) {
//                        addDisturbance(
//                            "Narcissistic Personality Disorder",
//                            "Individuals with this disorder have an inflated sense of self-importance, a constant need for admiration, and a lack of empathy for others. They may exploit others to achieve their own goals.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup8 >= 4) {
//                        addDisturbance(
//                            "The Obsessive-Compulsive Personality Disorder",
//                            "characterized by a pervasive preoccupation with orderliness, perfectionism, and control. Individuals with OCPD may have an excessive focus on rules, details, and organization, often at the expense of flexibility and efficiency. They may set unrealistically high standards for themselves and others, and they may become distressed when these standards are not met. People with OCPD may also exhibit rigidity in their thinking and reluctance to delegate tasks to others. Despite their desire for perfection, their preoccupation with details can interfere with their ability to complete tasks in a timely manner. Treatment for OCPD often involves therapy aimed at reducing perfectionism, increasing flexibility, and improving interpersonal relationships.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup9 >= 4) {
//                        addDisturbance(
//                            "The Avoidant Personality Disorder",
//                            "characterized by feelings of inadequacy, hypersensitivity to criticism, and social inhibition. Individuals with this disorder typically avoid social interactions and situations that involve interpersonal contact due to intense fear of rejection, humiliation, or embarrassment. They may perceive themselves as socially inept or inferior to others, leading to a reluctance to engage in new activities or take risks. People with Avoidant Personality Disorder often desire close relationships but may struggle to initiate or maintain them due to their fear of being disliked or judged. Treatment typically involves therapy aimed at building self-esteem, improving social skills, and challenging negative beliefs about oneself and others.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup10 >= 4) {
//                        addDisturbance(
//                            "The Dependent Personality Disorder",
//                            "characterized by an excessive need to be taken care of and a fear of separation or abandonment. Individuals with this disorder may have difficulty making everyday decisions without reassurance or advice from others and may rely on others to assume responsibility for major areas of their life. They may feel helpless when alone and may go to great lengths to avoid being alone. People with Dependent Personality Disorder often have difficulty expressing disagreement with others and may tolerate mistreatment or abuse in order to maintain their relationships. Treatment typically involves therapy aimed at building self-confidence, assertiveness skills, and fostering independence.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup11 >= 4) {
//                        addDisturbance(
//                            "The Passive-Aggressive Personality Disorder ",
//                            "Passive-aggressive behavior involves expressing negative feelings or resistance indirectly, often through subtle or covert means. This can include procrastination, intentional inefficiency, stubbornness, sulking, or subtle acts of defiance. Individuals may appear compliant on the surface but may resist or sabotage tasks or expectations in indirect ways. Treatment typically involves therapy aimed at addressing underlying issues such as unexpressed anger, resentment, or frustration, and developing healthier communication and coping strategies.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup12 >= 5) {
//                        addDisturbance(
//                            "The Depressive Personality Disorder",
//                            "The Depressive Personality, although not recognized as a specific disorder, often entails a pervasive pattern of negative thinking, low self-esteem, and a tendency toward sadness or hopelessness. Individuals may struggle with persistent feelings of worthlessness, guilt, and social withdrawal. While not diagnosable on its own, these traits can significantly impact daily functioning and interpersonal relationships, warranting attention and support from mental health professionals.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup13 >= 5) {
//                        addDisturbance(
//                            "The Self-Defeating Personality Disorder",
//                            " known as Self-Defeating Personality Disorder (SDPD), is characterized by behaviors that undermine one's own success and well-being. Individuals with this disorder may engage in self-sabotaging behaviors or repeatedly put themselves in situations where failure is likely, despite desiring positive outcomes. This pattern of behavior often stems from deep-seated feelings of unworthiness, shame, or guilt. People with SDPD may unconsciously seek to confirm negative beliefs about themselves, leading to a cycle of self-defeat. Treatment typically involves therapy aimed at addressing underlying issues, building self-esteem, and developing healthier coping strategies.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup14 >= 4) {
//                        addDisturbance(
//                            "The Sadistic Personality Disorder",
//                            " characterized by a pervasive pattern of cruelty, aggression, and hostility towards others. Individuals with this disorder may derive pleasure from inflicting physical, emotional, or psychological pain on others. They may display a lack of empathy or remorse for their actions and may seek positions of power or authority to exert control over others. Sadistic tendencies can manifest in various forms, ranging from subtle manipulation to overt acts of violence. Treatment for Sadistic Personality Disorder typically involves therapy aimed at addressing underlying issues, promoting empathy, and teaching healthy ways of relating to others. Additionally, legal intervention may be necessary in cases where individuals engage in criminal behavior.",
//                            userDisturbancesRef
//                        )
//                    }
//                    if (countGroup15 >= 4) {
//                        addDisturbance(
//                            "\n" +
//                                    "The Masochistic Personality Disorder",
//                            " known as Self-Defeating Personality Disorder (SDPD), is characterized by a pattern of self-sabotaging behaviors and a tendency to seek out situations that lead to suffering or humiliation. Individuals with this disorder may derive pleasure or satisfaction from experiencing pain, deprivation, or punishment. They may feel unworthy of happiness or success and may unconsciously seek out relationships or situations that confirm their negative beliefs about themselves. Treatment typically involves therapy aimed at addressing underlying issues, building self-esteem, and developing healthier coping strategies.",
//                            userDisturbancesRef
//                        )
//                    }


                    // Redirect to the next activity after processing
                    val intent = Intent(this, AfterTest::class.java)
                    startActivity(intent)
                }


            } else {
                // Display a message to the user to answer all questions
                Toast.makeText(
                    this,
                    "Please answer all questions before proceeding.",
                    Toast.LENGTH_SHORT
                ).show()
            }

        }
    }

    private fun addQuestions() {
        questionList.add(Question("1- Do you doubt the loyalty of friends?", "Yes", "No"))
        questionList.add(
            Question(
                "2- Is it easy for you to forgive those who wrong you?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "3- If someone insults you, do you get angry and retaliate?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "4- Do you refrain from sharing your secrets with others to avoid them being used against you?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "5- Do you need to be vigilant to avoid being harmed by others?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "6- Do you often understand the hidden meaning behind what people say or do?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "7- Is it better for others not to know information about you?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "8- Do you need fo be alert to avoid being taken advantage of by others?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "9- Do you often suspect that others are talking about you?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "10- Do you organize your belongings in a way that holds personal meaning to you?",
                "Yes",
                "No"
            )
        )
        questionList.add(Question("11- Do things happen just by thinking about them?", "Yes", "No"))
        questionList.add(
            Question(
                "12- Do you often see your face changing in the mirror?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "13- Do you feel uncomfortable in situations where there are unfamiliar people?",
                "Yes",
                "No"
            )
        )
        questionList.add(Question("14- Rarely do I show my emotions to others", "Yes", "No"))
        questionList.add(
            Question(
                "15- Do others understand my feelings before I express them?",
                "Yes",
                "No"
            )
        )
        questionList.add(
            Question(
                "16- Can you communicate with others through thoughts or a sixth sense?",
                "Yes",
                "No"
            )
        )
//        questionList.add(
//            Question(
//                "17- Do you not like to form close relationships with others?",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "18- Do you not feel a sense of belonging to anything?",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "19- Do you not enjoy any social relationships with others?",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "20- Do you not derive pleasure from engaging in any activities?",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("21- Do you not have close friends?", "Yes", "No"))
//        questionList.add(Question("22- Do you not care about praise from others?", "Yes", "No"))
//        questionList.add(
//            Question(
//                "23- Do you appear emotionally cold in front of others?",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("24- Do you not care about criticism from others?", "Yes", "No"))
//        questionList.add(Question("25- Rarely do I plan for the future", "Yes", "No"))
//        questionList.add(Question("26- I often fail to meet my financial obligations", "Yes", "No"))
//        questionList.add(Question("27- I often fail to meet my financial obligations", "Yes", "No"))
//        questionList.add(Question("28- I frequently argue with others", "Yes", "No"))
//        questionList.add(Question("29- I find it difficult to comply with rules", "Yes", "No"))
//        questionList.add(
//            Question(
//                "30- I have no problem lying to gain personal benefit",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("31- Rarely do I feel regret", "Yes", "No"))
//        questionList.add(Question("32- I constantly experience work-related failures", "Yes", "No"))
//        questionList.add(Question("33- I have mood swings", "Yes", "No"))
//        questionList.add(Question("34- When I get angry, I lose control of myself", "Yes", "No"))
//        questionList.add(Question("35- I feel bored and empty", "Yes", "No"))
//        questionList.add(
//            Question(
//                "36- I panic when someone important to me is about to leave me",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "37- I often feel compelled to perform certain actions",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "38- My personal relationships with others are unstable",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("39- I often threaten to harm myself", "Yes", "No"))
//        questionList.add(
//            Question(
//                "40- My personality varies from one situation to another",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "41- I feel uncomfortable if I'm not the center of attention",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("42- My emotions are superficial and unstable", "Yes", "No"))
//        questionList.add(
//            Question(
//                "43- I prefer talking about general topics without getting into details",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "44- I tend to exaggerate when talking about myself",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "45- I always strive to have a noticeable appearance",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "46- I am often influenced by the opinions and ideas of others",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("47- I tend to overexpress my emotions", "Yes", "No"))
//        questionList.add(Question("48- I can't stand waiting to get what I want", "Yes", "No"))
//        questionList.add(Question("49- I am very sensitive to others' opinions of me", "Yes", "No"))
//        questionList.add(
//            Question(
//                "50- Sometimes I resort to others' hypocrisy to get what I want",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("51- I believe that others envy me", "Yes", "No"))
//        questionList.add(
//            Question(
//                "52- I only associate with known and important personalities",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("53- I often envy others for their abilities", "Yes", "No"))
//        questionList.add(
//            Question(
//                "54- I tend to exaggerate when describing my achievements and abilities",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "55- I always expect to receive special treatment from others",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "56- I am always preoccupied with limitless success dreams",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "57- I always focus on small details when discussing any topic",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("58- I strive for perfection in all my work", "Yes", "No"))
//        questionList.add(
//            Question(
//                "59- I don't care about engaging in social activities or hobbies",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "60- I don't compromise on matters related to ethics",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "61- I find it difficult to get rid of useless things or junk",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "62- It's hard for me to delegate my work to someone else",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "63- It's important to save money for future uncertainties",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "64- I am not preoccupied with anything other than my work",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "65- Any criticism or disapproval hurts my feelings.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "66- I don't have intimate people whom I trust with my secrets.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "67- If I am sure that others will love me, I establish a relationship with them.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "68- I avoid any social activities that involve interacting with others.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "69- I don't accept tasks or responsibilities that require dealing with the public.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("70- I fear that others will notice my emotions.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "71- I often exaggerate the dangers that I will face in my future work.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "72- I am reserved in my relationships with others.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "73- I find it difficult to start conversations with others.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("74- I seek advice and guidance from others.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "75- I often rely on others to handle some personal matters.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "76- I avoid disagreeing with others for fear of angering them.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("77- I feel helpless when I am alone.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "78- I always seek a close relationship with someone who supports me.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "79- I find it difficult to initiate new activities on my own.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "80- I am constantly worried that someone I trust will betray me.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "81- I often delay tasks even when others expect them to be completed.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "82- I intentionally work slowly when I personally don't want to do something.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "83- I rarely respect my superiors (or any authority figure).",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "84- I believe that I perform my tasks better than others think.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "85- I don't accept suggestions from others to improve my performance.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "86- I often pretend to forget to avoid doing certain tasks.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "87- I argue when asked to do something I don't want to do.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("88- I am constantly annoyed and angry.", "Yes", "No"))
//        questionList.add(Question("89- I feel intense sadness and misery.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "90- I feel hopeless and have lost faith in the future.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("91- I feel extremely guilty and worthless.", "Yes", "No"))
//        questionList.add(Question("92- My appetite is poor.", "Yes", "No"))
//        questionList.add(Question("93- I wake up tired in the morning.", "Yes", "No"))
//        questionList.add(Question("94- I have thoughts of getting rid of myself.", "Yes", "No"))
//        questionList.add(Question("95- I feel that something will happen to me.", "Yes", "No"))
//        questionList.add(Question("96- I have lost interest in others.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "97- Most of the people I trusted have abandoned me.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "98- I often put myself in situations that lead to exploitation.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "99- I refuse help from others so as not to bother them.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "100- I don't feel happy even if I achieve success.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "101- I often say or do things that make others angry with me.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "102- I often say or do things that make others angry with me.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "103- I sacrifice myself for others even if they don't ask for it.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "104- I often fail to achieve the personal goals I set for myself.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "105- I often fail to achieve the personal goals I set for myself.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "106- I enjoy watching violent sports (wrestling, boxing).",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "107- I tend to harm others to ensure control over them.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "108- My punishment for the wrongdoer is always in front of others.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "109- I force others to obey my orders, even by force.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("110- I often belittle others.", "Yes", "No"))
//        questionList.add(Question("111- I don't care about the feelings of others.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "112- I am harsh in punishing anyone I am responsible for (child, spouse, student).",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "113- I don't mind when others direct their aggression towards me.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("114- I don't care about people who mock me.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "115- I don't object to people who hinder my interests.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("116- Hit the beloved like eating raisins.", "Yes", "No"))
//        questionList.add(
//            Question(
//                "117- I can endure the punishment and abandonment of the person I love.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(
//            Question(
//                "118- I don't mind when others ask me to fulfill their demands.",
//                "Yes",
//                "No"
//            )
//        )
//        questionList.add(Question("119- Be the oppressed and not the oppressor.", "Yes", "No"))
//        questionList.add(Question("120- I don't mind being the victim.", "Yes", "No"))

    }

    private fun countYesAnswers(startIndex: Int, endIndex: Int): Int {
        var count = 0
        for (i in (startIndex - 1) until endIndex) {
            val question = questionList[i]
            if (question.selectedOption == "Yes") {
                count++
            }
        }
        return count
    }

    private fun addDisturbance(
        title: String,
        description: String,
        userDisturbancesRef: DatabaseReference
    ) {
        // Create a Disturbance object
        val disturbance = Disturbance(title, description)

        // Save the Disturbance under the user's unique ID in Firebase Database
        userDisturbancesRef.push().setValue(disturbance)
            .addOnFailureListener { e ->
                // Handle any errors in saving to database
                Toast.makeText(this, "Failed to save disturbance: ${e.message}", Toast.LENGTH_SHORT)
                    .show()
            }
    }
}