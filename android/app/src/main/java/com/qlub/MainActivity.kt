package com.qlub
import android.os.Bundle
import androidx.fragment.app.FragmentFactory
import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint.fabricEnabled
import com.facebook.react.defaults.DefaultReactActivityDelegate

class MainActivity : ReactActivity() {

  /**
   * Returns the name of the main component registered from JavaScript. This is used to schedule
   * rendering of the component.
   */
  override fun getMainComponentName(): String = "qlub"

  override fun onCreate(savedInstanceState: Bundle?) {
    // Configure react-native-screens fragment factory if available
    try {
      val fragmentFactoryClass = Class.forName("com.swmansion.rnscreens.RNScreensFragmentFactory")
      val fragmentFactory = fragmentFactoryClass.getDeclaredConstructor().newInstance() as FragmentFactory
      supportFragmentManager.fragmentFactory = fragmentFactory
    } catch (e: ClassNotFoundException) {
      // react-native-screens not available, skip fragment factory setup
    }
    super.onCreate(savedInstanceState)
  }

  /**
   * Returns the instance of the [ReactActivityDelegate]. We use [DefaultReactActivityDelegate]
   * which allows you to enable New Architecture with a single boolean flags [fabricEnabled]
   */
  override fun createReactActivityDelegate(): ReactActivityDelegate =
      DefaultReactActivityDelegate(this, mainComponentName, fabricEnabled)
}
