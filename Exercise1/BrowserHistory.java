public class BrowserHistory {
    private final Stack backStack;
    private final Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }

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

    public void displayCurrentPage() {
        System.out.println("Current page: " + (currentPage == null ? "(none)" : currentPage));
    }

    public void displayHistory() {
        displayCurrentPage();
        System.out.print("Back stack (top -> bottom): ");
        backStack.display();
        System.out.println();
        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();
        System.out.println();
    }

    private void clearStack(Stack stack) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
    }
}
