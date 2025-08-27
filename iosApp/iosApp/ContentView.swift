import SwiftUI
import shared

struct ContentView: View {
	let greet = Greeting().greet()

	var body: some View {
		Text(greet)
            .background(Color.gray)
            .padding(8)
            .background(Color.red)
            .padding(100)
            .background(Color.black)
            
	}
}

struct ContentView_Previews: PreviewProvider {
	static var previews: some View {
		ContentView()
	}
}
