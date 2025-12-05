package com.example.mobile_software_project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

/**
 * 퀴즈 한 문제를 정의하는 데이터 클래스.
 * answer는 options 리스트에서 정답의 index.
 */
data class Quiz(
    val question: String,
    val options: List<String>,
    val answer: Int
)

/**
 * 전체 퀴즈 데이터.
 * topic(key)별로 Quiz 리스트를 매핑한 구조.
 */
val quizData = mapOf(
    "it" to listOf(
        Quiz(
            question = "1 byte는 몇 bit인가?",
            options = listOf("8bit", "4bit", "2bit", "16bit"),
            answer = 0
        ),
        Quiz(
            question = "HTML의 역할은?",
            options = listOf("웹 문서 구조 정의", "데이터베이스 관리", "시스템 보안", "이미지 편집"),
            answer = 0
        ),
        Quiz(
            question = "OS가 아닌 것은?",
            options = listOf("Photoshop", "Windows", "Linux", "Android"),
            answer = 0
        ),
        Quiz(
            question = "CPU의 주요 역할은?",
            options = listOf("연산 처리", "전력 공급", "네트워크 연결", "음향 출력"),
            answer = 0
        ),
        Quiz(
            question = "프로그래밍 언어가 아닌 것?",
            options = listOf("Excel", "Python", "Java", "C++"),
            answer = 0
        ),
        Quiz(
            question = "LAN은 무엇의 약자?",
            options = listOf("Local Area Network", "Long Access Node", "Large Area Network", "Link Access Net"),
            answer = 0
        ),
        Quiz(
            question = "데이터베이스 언어는?",
            options = listOf("SQL", "HTML", "CSS", "JPEG"),
            answer = 0
        ),
        Quiz(
            question = "Android 기본 개발 언어는?",
            options = listOf("Kotlin", "Swift", "Go", "PHP"),
            answer = 0
        ),
        Quiz(
            question = "Git의 주요 기능은?",
            options = listOf("버전 관리", "파일 압축", "음향 처리", "네트워크 공유"),
            answer = 0
        ),
        Quiz(
            question = "IPv4 주소의 형태는?",
            options = listOf("0~255의 숫자 4개 조합", "0~100 숫자 2개", "16진수 8개", "문자 10개"),
            answer = 0
        )
    ),

    "history" to listOf(
        Quiz(
            question = "한글을 창제한 왕은?",
            options = listOf("세종", "숙종", "영조", "인조"),
            answer = 0
        ),
        Quiz(
            question = "조선의 마지막 왕은?",
            options = listOf("순종", "영조", "정조", "철종"),
            answer = 0
        ),
        Quiz(
            question = "고려 건국자는?",
            options = listOf("왕건", "궁예", "견훤", "연개소문"),
            answer = 0
        ),
        Quiz(
            question = "신라 최고의 전성기를 이끈 왕은?",
            options = listOf("진흥왕", "문무왕", "헌덕왕", "원성왕"),
            answer = 0
        ),
        Quiz(
            question = "임진왜란 첫 전투로 유명한 전투는?",
            options = listOf("옥포해전", "한산도대첩", "명량해전", "행주대첩"),
            answer = 0
        ),
        Quiz(
            question = "발해 건국자는?",
            options = listOf("대조영", "장수왕", "고이왕", "근초고왕"),
            answer = 0
        ),
        Quiz(
            question = "독립신문을 창간한 인물은?",
            options = listOf("서재필", "이승만", "김구", "신채호"),
            answer = 0
        ),
        Quiz(
            question = "3·1 운동 연도는?",
            options = listOf("1919년", "1918년", "1920년", "1931년"),
            answer = 0
        ),
        Quiz(
            question = "조선 말 개항한 첫 항구는?",
            options = listOf("부산", "인천", "원산", "군산"),
            answer = 0
        ),
        Quiz(
            question = "을사늑약이 체결된 연도는?",
            options = listOf("1905년", "1910년", "1895년", "1907년"),
            answer = 0
        )
    ),
    "science2" to listOf(
        Quiz(
            question = "물의 화학식은?",
            options = listOf("H₂O", "H₂", "O₂", "CO₂"),
            answer = 0
        ),
        Quiz(
            question = "식물의 광합성이 일어나는 곳은?",
            options = listOf("미토콘드리아", "엽록체", "세포벽", "액포"),
            answer = 1
        ),
        Quiz(
            question = "액체가 기체가 되는 과정은?",
            options = listOf("융해", "기화", "응고", "승화"),
            answer = 1
        ),
        Quiz(
            question = "물질을 구성하는 기본 입자는?",
            options = listOf("분자", "세포", "기관", "원자"),
            answer = 3
        ),
        Quiz(
            question = "원자의 중심에 위치하며 양성자와 중성자로 이루어진 것은?",
            options = listOf("전자", "분자", "원자핵", "오비탈"),
            answer = 2
        ),
        Quiz(
            question = "혈액을 온몸과 폐로 순환시키기 위해 펌프 역할을 하는 인체의 기관은?",
            options = listOf("심장", "간", "폐", "위"),
            answer = 0
        ),
        Quiz(
            question = "지구 대기권에서 오존층이 존재하는 곳은?",
            options = listOf("성층권", "대류권", "열권", "중간권"),
            answer = 0
        ),
        Quiz(
            question = "생물의 유전 정보를 저장하고 다음 세대로 전달하는 역할을 하는 분자는?",
            options = listOf("RNA", "DNA", "단백질", "ATP"),
            answer = 1
        ),
        Quiz(
            question = "생명체 내에서 화학 반응 속도를 높여주며, 반응 전후 변하지 않는 생체 촉매는?",
            options = listOf("호르몬", "비타민", "탄수화물", "효소"),
            answer = 3
        ),
        Quiz(
            question = "원자들이 전자를 주고받아 이온이 된 후 정전기적 인력으로 형성되는 결합은?",
            options = listOf("이온결합", "금속결합", "공유결합", "수소결합"),
            answer = 0
        )
    ),
    "idiom" to listOf(
        Quiz(
            question = "고생 끝에 즐거움이 온다는 뜻의 사자성어는?",
            options = listOf("고진감래", "사필귀정", "새옹지마", "와신상담"),
            answer = 0
        ),
        Quiz(
            question = "일이 물 흐르듯 거침없이 빠르게 진행됨을 뜻하는 사자성어는?",
            options = listOf("어부지리", "이심전심", "일사천리", "우유부단"),
            answer = 2
        ),
        Quiz(
            question = "가까이 있으면서도 만나지 못함을 안타까워하는 뜻의 사자성어는?",
            options = listOf("화룡점정", "주마간산", "지척지간", "격세지감"),
            answer = 2
        ),
        Quiz(
            question = "아무리 가르쳐도 알아듣지 못하는 사람에게 하는 말을 비유한 사자성어는?",
            options = listOf("결초보은", "우이독경", "동병상련", "막역지우"),
            answer = 1
        ),
        Quiz(
            question = "자기에게 유리하도록 억지로 끌어 붙여 행동하는 것을 비유하는 사자성어는?",
            options = listOf("권선징악", "대기만성", "감언이설", "아전인수"),
            answer = 3
        ),
        Quiz(
            question = "우물 안에서 하늘을 본다는 뜻으로 견문이 좁음을 의미하는 사자성어는?",
            options = listOf("좌정관천", "파죽지세", "허심탄회", "이열치열"),
            answer = 0
        ),
        Quiz(
            question = "눈 아래 사람이 없다는 뜻으로 매우 거만한 태도를 비유하는 사자성어는?",
            options = listOf("백년해로", "안하무인", "자가당착", "이열치열"),
            answer = 1
        ),
        Quiz(
            question = "대나무를 쪼개는 듯한 기세로 막을 수 없는 기세를 뜻하는 사자성어는?",
            options = listOf("절치부심", "주객전도", "파죽지세", "동병상련"),
            answer = 2
        ),
        Quiz(
            question = "은혜가 뼈에 새겨져 잊기 어려움을 뜻하는 사자성어는?",
            options = listOf("전전긍긍", "설상가상", "일념통천", "각골난망"),
            answer = 3
        ),
        Quiz(
            question = "겉보기는 화려하지만 실제로는 보잘것없는 것을 뜻하는 사자성어는?",
            options = listOf("외유내강", "허장성세", "구밀복검", "외화내빈"),
            answer = 3
        )
    )
)


/**
 * 퀴즈 화면.
 * 문제 표시, 선택지 섞기, 정답/오답 표시, 점수 계산, 오답 저장 등의 모든 로직을 포함한다.
 */
@Composable
fun QuizScreen(
    topic: String,
    soundManager: SoundManager,
    onFinish: (finalScore: Int, incorrectList: List<IncorrectQuestion>) -> Unit
) {
    val originalList = quizData[topic]!!                  // 해당 주제의 문제 리스트
    val quizzes = remember { originalList.shuffled() }    // 매 실행마다 문제 순서를 섞음

    var index by remember { mutableStateOf(0) }           // 현재 문제 번호
    var Score by remember { mutableStateOf(0) }           // 정답 개수
    var answerState by remember { mutableStateOf<String?>(null) } // "correct", "wrong" 또는 null
    val incorrectList = remember { mutableStateListOf<IncorrectQuestion>() } // 오답 기록

    val current = quizzes[index]                          // 현재 문제

    // 보기(text)와 원래 index를 묶어서 보기 순서를 섞기
    val shuffledOptions = remember(index) {
        current.options.mapIndexed { i, text -> i to text }.shuffled()
    }

    /**
     * 정답/오답 선택 후 0.7초 정도 표시한 뒤 자동으로 다음 문제로 이동.
     * 마지막 문제라면 onFinish 콜백 호출.
     */
    LaunchedEffect(answerState) {
        if (answerState != null) {
            delay(700)
            answerState = null

            if (index < quizzes.size - 1) {
                index++
            } else {
                onFinish(Score, incorrectList)
            }
        }
    }

    // 전체 UI 구성
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F6FB))
            .padding(20.dp)
    ) {

        /** ------------------ 진행바 ------------------ */
        Text("Quiz Progress", fontWeight = FontWeight.Bold, fontSize = 24.sp)
        LinearProgressIndicator(
            progress = (index + 1) / quizzes.size.toFloat(),
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(20.dp)),
            color = Color(0xFF6C8EF5),
            trackColor = Color(0xFFE2E6F3)
        )

        Spacer(Modifier.height(24.dp))

        /** ------------------ 문제 카드 ------------------ */
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF1E6)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("Q${index + 1}", fontSize = 18.sp, color = Color(0xFFFC8E6C))
                Spacer(Modifier.height(6.dp))
                Text(current.question, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }

        /** ------------------ 정답/오답 표시 ------------------ */
        if (answerState != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            if (answerState == "correct") Color(0xFFDFFFE3)
                            else Color(0xFFFFE2E2)
                    )
                ) {
                    Text(
                        text = if (answerState == "correct") "정답! ✔" else "오답! ✖",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (answerState == "correct") Color(0xFF2E8B57)
                        else Color(0xFFE53935),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(30.dp))

        /** ------------------ 선택지 목록 ------------------ */
        shuffledOptions.forEach { (originalIndex, text) ->
            OptionCard(
                text = text,
                onClick = {
                    if (answerState != null) return@OptionCard // 정답 표시 중일 때 중복 클릭 방지

                    val correct = originalIndex == current.answer
                    val correctAnswer = current.options[current.answer]

                    if (correct) {
                        Score++
                        answerState = "correct"
                        soundManager.playCorrect()
                    } else {
                        answerState = "wrong"
                        soundManager.playWrong()

                        // 오답 기록 저장
                        incorrectList.add(
                            IncorrectQuestion(
                                question = current.question,
                                correctAnswer = correctAnswer,
                                selectedOption = text
                            )
                        )
                    }
                }
            )
            Spacer(Modifier.height(14.dp))
        }
    }
}


/**
 * 선택지 하나를 나타내는 카드 UI.
 * 사용자가 선택하면 onClick 실행.
 */
@Composable
fun OptionCard(
    text: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE7EEFF)),
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = text,
                fontSize = 18.sp,
                color = Color(0xFF4A64C6),
                modifier = Modifier.padding(start = 20.dp)
            )
        }
    }
}

