// data/SpamResponse.kt
package com.example.spamvision.data

import com.google.gson.annotations.SerializedName

data class SpamResponse(
    val id: String,
    val mensaje: String,
    val tipo: String,                    // "Spam" o "No Spam"
    val scoring: Double,                 // 0.0 - 1.0

    // Resultados del AFD
    @SerializedName("afd_resultado")
    val afdResultado: String,            // "SPAM" o "NO-SPAM"

    @SerializedName("afd_score")
    val afdScore: Double,

    // Resultados del modelo BETO
    @SerializedName("beto_prediccion")
    val betoPrediccion: String,          // "spam" o "ham"

    @SerializedName("beto_confianza")
    val betoConfianza: Double,

    @SerializedName("beto_prob_spam")
    val betoProbSpam: Double,

    @SerializedName("beto_prob_ham")
    val betoProbHam: Double,

    val timestamp: String
)
