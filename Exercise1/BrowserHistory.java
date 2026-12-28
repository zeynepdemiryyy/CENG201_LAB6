// Simulates browser navigation using two linked stacks and a current page.
public class BrowserHistory {
    // Back stores pages behind the current page; forward stores pages ahead.
    private final Stack backStack;
    private final Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null; // No page has been visited yet.
    }

    // Visiting a new URL saves the old page and invalidates forward history.
    public void visit(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL cannot be null or blank.");
        }
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        clearStack(forwardStack);
        System.out.println("Visited: " + currentPage);
    }

    // Move one page backward: current page goes to forward, previous page becomes current.
    public String goBack() {
        if (backStack.isEmpty()) {
            System.out.println("Cannot go back!");
            return null;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        System.out.println("Went back to: " + currentPage);
        return currentPage;
    }

    // Move one page forward: current page goes to back, next page becomes current.
    public String goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("Cannot go forward!");
            return null;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        System.out.println("Went forward to: " + currentPage);
        return currentPage;
    }

    // Display the page currently open in the simulated browser.
    public void displayCurrentPage() {
        System.out.println("Current page: " + (currentPage == null ? "(none)" : currentPage));
    }

    // Show both stacks so the navigation state can be checked.
    public void displayHistory() {
        displayCurrentPage();
        System.out.print("Back stack (top -> bottom): ");
        backStack.display();
        System.out.println();
        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();
        System.out.println();
    }

    // Remove every forward entry after a new page is visited.
    private void clearStack(Stack stack) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
    }
}
