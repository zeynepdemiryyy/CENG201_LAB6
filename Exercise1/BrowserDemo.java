// Demonstrates back/forward navigation and the clearing of forward history.
public class BrowserDemo {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        // Build an initial browsing history.
        browser.visit("google.com");
        browser.visit("youtube.com");

        // Move backward and then forward through the existing history.
        browser.goBack();
        browser.goForward();

        // A new visit after going back discards the old forward history.
        browser.goBack();
        browser.visit("Facebook.com");
        browser.visit("stackoverflow.com");

        System.out.println();
        browser.displayHistory();
    }
}
