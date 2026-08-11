package org.arvarik.openai.core.api.finetunes

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.arvarik.openai.core.api.OpenAIRequest

/**
 * Request object for the retrieve fine-tune API.
 *
 * @see [Retrieve Fine-Tune API](https://beta.openai.com/docs/api-reference/fine-tunes/retrieve)
 */
@Serializable
data class RetrieveFineTuneRequest(
    /**
     * The ID of the fine-tune request.
     */
    @SerialName("fine_tune_id")
    val fineTuneId: String,
) : OpenAIRequest
