import java.util.*;

public class LibrarySystem {
    private ArrayList<Book> bookList;
    private HashSet<String> uniqueGenres;
    private HashMap<Integer, Book> bookMap;

    public LibrarySystem() {
        bookList = new ArrayList<>();
        uniqueGenres = new HashSet<>();
        bookMap = new HashMap<>();
    }

    // 添加图书
    public void addBook(Book book) {
        bookList.add(book);
        uniqueGenres.add(book.getGenre());
        bookMap.put(book.getId(), book);
        System.out.println("已添加: " + book);
    }

    // 删除包含关键词的图书（使用Iterator）
    public int removeBooksByKeyword(String keyword) {
        int removedCount = 0;
        Iterator<Book> iterator = bookList.iterator();

        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getTitle().contains(keyword)) {
                iterator.remove();
                bookMap.remove(book.getId());
                removedCount++;
                System.out.println("已删除: " + book);
            }
        }

        // 更新类型集合
        uniqueGenres.clear();
        for (Book book : bookList) {
            uniqueGenres.add(book.getGenre());
        }

        return removedCount;
    }

    // 通过ID查找（O(1)复杂度）
    public Book findBookById(int id) {
        return bookMap.get(id);
    }

    // 显示系统状态
    public void displayStatus() {
        System.out.println("\n========== 图书管理系统状态 ==========");

        System.out.println("\n【图书列表 - 按添加顺序】");
        if (bookList.isEmpty()) {
            System.out.println("  暂无图书");
        } else {
            for (int i = 0; i < bookList.size(); i++) {
                System.out.println("  " + (i+1) + ". " + bookList.get(i));
            }
        }

        System.out.println("\n【图书类型 - 唯一值】");
        if (uniqueGenres.isEmpty()) {
            System.out.println("  暂无类型");
        } else {
            for (String genre : uniqueGenres) {
                System.out.println("  • " + genre);
            }
        }

        System.out.println("\n【ID查找表】");
        if (bookMap.isEmpty()) {
            System.out.println("  暂无图书");
        } else {
            for (Integer id : bookMap.keySet()) {
                System.out.println("  ID " + id + " → " + bookMap.get(id).getTitle());
            }
        }

        System.out.println("\n【统计】图书总数: " + bookList.size());
        System.out.println("====================================\n");
    }
}

