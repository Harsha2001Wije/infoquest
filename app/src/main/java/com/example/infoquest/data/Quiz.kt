package com.example.infoquest.data

import android.os.Parcel
import android.os.Parcelable

data class Quiz(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val difficulty: String,
    val estimatedTime: String,
    val questions: List<Question>,
    val imageUrl: String? = null,
    val totalQuestions: Int = questions.size,
    var isBookmarked: Boolean = false
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.createTypedArrayList(Question.CREATOR) ?: emptyList(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(id)
        parcel.writeString(title)
        parcel.writeString(description)
        parcel.writeString(category)
        parcel.writeString(difficulty)
        parcel.writeString(estimatedTime)
        parcel.writeTypedList(questions)
        parcel.writeString(imageUrl)
        parcel.writeInt(totalQuestions)
        parcel.writeByte(if (isBookmarked) 1 else 0)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Quiz> {
        override fun createFromParcel(parcel: Parcel): Quiz = Quiz(parcel)
        override fun newArray(size: Int): Array<Quiz?> = arrayOfNulls(size)
    }
}

data class Question(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String? = null,
    val hint: String? = null
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.createStringArrayList() ?: emptyList(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(id)
        parcel.writeString(question)
        parcel.writeStringList(options)
        parcel.writeInt(correctAnswerIndex)
        parcel.writeString(explanation)
        parcel.writeString(hint)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Question> {
        override fun createFromParcel(parcel: Parcel): Question = Question(parcel)
        override fun newArray(size: Int): Array<Question?> = arrayOfNulls(size)
    }
}

data class QuizResult(
    val quizId: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val timeTaken: Long, // in milliseconds
    val answeredQuestions: List<UserAnswer>
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readInt(),
        parcel.readInt(),
        parcel.readLong(),
        parcel.createTypedArrayList(UserAnswer.CREATOR) ?: emptyList()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(quizId)
        parcel.writeInt(totalQuestions)
        parcel.writeInt(correctAnswers)
        parcel.writeLong(timeTaken)
        parcel.writeTypedList(answeredQuestions)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<QuizResult> {
        override fun createFromParcel(parcel: Parcel): QuizResult = QuizResult(parcel)
        override fun newArray(size: Int): Array<QuizResult?> = arrayOfNulls(size)
    }
}

data class UserAnswer(
    val questionId: String,
    val selectedAnswerIndex: Int,
    val isCorrect: Boolean,
    val timeTaken: Long // in milliseconds
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readInt(),
        parcel.readByte() != 0.toByte(),
        parcel.readLong()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(questionId)
        parcel.writeInt(selectedAnswerIndex)
        parcel.writeByte(if (isCorrect) 1 else 0)
        parcel.writeLong(timeTaken)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<UserAnswer> {
        override fun createFromParcel(parcel: Parcel): UserAnswer = UserAnswer(parcel)
        override fun newArray(size: Int): Array<UserAnswer?> = arrayOfNulls(size)
    }
}
