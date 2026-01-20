package com.tesoroxp.sdk

import androidx.annotation.ColorInt

/**
 * Presentation options for the Value Wall.
 *
 * Use these options to customize the appearance of the Value Wall
 * when presented via [Tesoro.showValueWall].
 *
 * @property closeButtonColor Custom close button color as an ARGB integer. If null, black is used.
 */
data class TesoroOptions(
    @ColorInt
    val closeButtonColor: Int? = null
) {
    /**
     * Builder for creating [TesoroOptions] instances.
     */
    class Builder {
        @ColorInt
        private var closeButtonColor: Int? = null

        /**
         * Sets the custom close button color.
         *
         * @param color The close button color as an ARGB integer.
         * @return This builder for chaining.
         */
        fun closeButtonColor(@ColorInt color: Int) = apply {
            this.closeButtonColor = color
        }

        /**
         * Builds the [TesoroOptions] instance.
         *
         * @return A new [TesoroOptions] with the configured values.
         */
        fun build() = TesoroOptions(
            closeButtonColor = closeButtonColor
        )
    }

    companion object {
        /**
         * Creates a new [Builder] instance.
         */
        @JvmStatic
        fun builder() = Builder()
    }
}
