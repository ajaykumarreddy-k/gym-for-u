package com.gymforu.app.ui.scanner

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Boolean
import kotlin.jvm.JvmStatic

public data class ScannerFragmentArgs(
  public val photoMode: Boolean = false,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putBoolean("photo_mode", this.photoMode)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("photo_mode", this.photoMode)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ScannerFragmentArgs {
      bundle.setClassLoader(ScannerFragmentArgs::class.java.classLoader)
      val __photoMode : Boolean
      if (bundle.containsKey("photo_mode")) {
        __photoMode = bundle.getBoolean("photo_mode")
      } else {
        __photoMode = false
      }
      return ScannerFragmentArgs(__photoMode)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ScannerFragmentArgs {
      val __photoMode : Boolean?
      if (savedStateHandle.contains("photo_mode")) {
        __photoMode = savedStateHandle["photo_mode"]
        if (__photoMode == null) {
          throw IllegalArgumentException("Argument \"photo_mode\" of type boolean does not support null values")
        }
      } else {
        __photoMode = false
      }
      return ScannerFragmentArgs(__photoMode)
    }
  }
}
