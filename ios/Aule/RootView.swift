import SwiftUI

/// The tutor in the browser, until the app does what the web does.
let playground = URL(string: "https://playground.meetaule.com/session/")!

struct RootView: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Text("welcome_title")
                .font(.largeTitle.bold())
            Text("welcome_body")
                .font(.body)
                .foregroundStyle(.secondary)
            Link(destination: playground) {
                Text("open_playground")
                    .frame(maxWidth: .infinity)
            }
            .buttonStyle(.borderedProminent)
        }
        .padding(24)
        .frame(maxHeight: .infinity, alignment: .center)
    }
}

#Preview {
    RootView()
}
