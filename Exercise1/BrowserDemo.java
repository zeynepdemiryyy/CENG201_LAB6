public class BrowserDemo {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        browser.visit("google.com");
        browser.visit("youtube.com");

        browser.goBack();
        browser.goForward();

        // Going back and visiting a new page clears the forward history.
        browser.goBack();
        browser.visit("Facebook.com");
        browser.visit("stackoverflow.com");

        System.out.println();
        browser.displayHistory();
    }
}
