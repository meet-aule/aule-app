import SwiftUI

@main
struct AuleApp: App {
    @Environment(\.scenePhase) private var phase

    var body: some Scene {
        WindowGroup {
            RootView()
                // The app switcher's snapshot shows nothing about a child: the
                // window is covered while the app is in the background.
                .overlay {
                    if phase == .background {
                        Color(.systemBackground).ignoresSafeArea()
                    }
                }
        }
    }
}
