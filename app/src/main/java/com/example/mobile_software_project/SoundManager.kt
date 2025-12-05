package com.example.mobile_software_project

import android.content.Context
import android.media.MediaPlayer

/**
 * 정답/오답 효과음을 재생하는 간단한 사운드 매니저 클래스.
 * QuizScreen 등에서 호출하여 사운드를 재생하도록 한다.
 */
class SoundManager(private val context: Context) {

    /**
     * 정답 사운드 재생
     */
    fun playCorrect() {
        MediaPlayer.create(context, R.raw.correct).start()
    }

    /**
     * 오답 사운드 재생
     */
    fun playWrong() {
        MediaPlayer.create(context, R.raw.wrong).start()
    }
}
