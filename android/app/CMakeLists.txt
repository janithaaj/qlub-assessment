cmake_minimum_required(VERSION 3.18)
project(QLub)

# This is a common utility script used by React Native apps.
# It's used to automatically link and setup dependencies.
include(/Users/macbook/Documents/projects/personal/interview-assignments/qlub/node_modules/react-native/ReactAndroid/cmake-utils/ReactNative-application.cmake)

# This function is defined in the script above and sets up the app.
apply_react_native_application_setup(
    # The name of the C++ library that will be built.
    # This is a placeholder, as the actual sources are
    # linked automatically by the React Native scripts.
    APP_NAME "main"
)
