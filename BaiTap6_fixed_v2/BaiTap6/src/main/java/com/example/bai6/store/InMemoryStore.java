package com.example.bai6.store;

import com.example.bai6.model.*;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryStore {
    private final PasswordEncoder passwordEncoder;

    private final Map<Integer, Category> categories = new LinkedHashMap<>();
    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();
    private final Map<String, List<Order>> ordersByUser = new ConcurrentHashMap<>();

    private final AtomicInteger categorySeq = new AtomicInteger(0);
    private final AtomicInteger accountSeq = new AtomicInteger(0);
    private final AtomicLong productSeq = new AtomicLong(0);
    private final AtomicLong orderSeq = new AtomicLong(1000);
    private final AtomicLong orderDetailSeq = new AtomicLong(5000);

    public InMemoryStore(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        Role adminRole = new Role(1, "ROLE_ADMIN");
        Role userRole = new Role(2, "ROLE_USER");

        Account admin = new Account();
        admin.setId(accountSeq.incrementAndGet());
        admin.setLoginName("admin");
        admin.setDisplayName("Quản trị viên");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRoles(new HashSet<>(Arrays.asList(adminRole, userRole)));
        accounts.put(admin.getLoginName(), admin);

        Account user = new Account();
        user.setId(accountSeq.incrementAndGet());
        user.setLoginName("user1");
        user.setDisplayName("Người dùng demo");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setRoles(new HashSet<>(Collections.singletonList(userRole)));
        accounts.put(user.getLoginName(), user);

        Category phone = saveCategory(newCategory("Điện thoại"));
        Category laptop = saveCategory(newCategory("Laptop"));
        Category tablet = saveCategory(newCategory("Tablet"));
        Category accessories = saveCategory(newCategory("Phụ kiện"));

        saveProduct(newProduct("iPhone 15 Pro Max", 33990000L,
                "https://images.unsplash.com/photo-1695048133142-1a20484d2569?auto=format&fit=crop&w=1200&q=80",
                phone,
                "Thiết kế titan sang trọng, chip mạnh, camera đẹp và pin ổn định cho người dùng cao cấp."));
        saveProduct(newProduct("Samsung Galaxy S24 Ultra", 28990000L,
                "https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?auto=format&fit=crop&w=1200&q=80",
                phone,
                "Màn hình lớn, bút S Pen tiện lợi, chụp zoom tốt và phù hợp làm việc lẫn giải trí."));
        saveProduct(newProduct("MacBook Air M3", 31990000L,
                "https://images.unsplash.com/photo-1517336714739-489689fd1ca8?auto=format&fit=crop&w=1200&q=80",
                laptop,
                "Mỏng nhẹ, pin lâu, hiệu năng mượt cho học tập, văn phòng và lập trình cơ bản."));
        saveProduct(newProduct("ASUS ROG Zephyrus G14", 38990000L,
                "https://images.unsplash.com/photo-1593642702744-d377ab507dc8?auto=format&fit=crop&w=1200&q=80",
                laptop,
                "Laptop hiệu năng cao cho thiết kế và gaming với ngoại hình hiện đại."));
        saveProduct(newProduct("iPad Air", 17990000L,
                "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?auto=format&fit=crop&w=1200&q=80",
                tablet,
                "Máy tính bảng gọn nhẹ, đẹp, phù hợp học tập, ghi chú và giải trí."));
        saveProduct(newProduct("AirPods Pro", 5990000L,
                "https://images.unsplash.com/photo-1606220588913-b3aacb4d2f46?auto=format&fit=crop&w=1200&q=80",
                accessories,
                "Tai nghe chống ồn tốt, kết nối nhanh, tiện dùng hàng ngày."));
    }

    private Category newCategory(String name) {
        Category category = new Category();
        category.setName(name);
        return category;
    }

    private Product newProduct(String name, Long price, String image, Category category, String description) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setImage(image);
        product.setCategory(category);
        product.setDescription(description);
        return product;
    }

    public synchronized Category saveCategory(Category category) {
        if (category.getId() == 0) {
            category.setId(categorySeq.incrementAndGet());
        }
        categories.put(category.getId(), category);
        return category;
    }

    public List<Category> getAllCategories() {
        return new ArrayList<>(categories.values());
    }

    public Category getCategoryById(Integer id) {
        return id == null ? null : categories.get(id);
    }

    public synchronized Product saveProduct(Product product) {
        if (product.getId() == null) {
            product.setId(productSeq.incrementAndGet());
        }
        products.put(product.getId(), product);
        return product;
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>(products.values());
        list.sort(Comparator.comparing(Product::getId).reversed());
        return list;
    }

    public Product getProductById(Long id) {
        return products.get(id);
    }

    public void deleteProduct(Long id) {
        products.remove(id);
    }

    public Account getAccountByLoginName(String loginName) {
        return accounts.get(loginName);
    }

    public synchronized Order saveOrder(String loginName, Order order) {
        order.setId(orderSeq.incrementAndGet());
        order.getOrderDetails().forEach(detail -> detail.setId(orderDetailSeq.incrementAndGet()));
        ordersByUser.computeIfAbsent(loginName, key -> new ArrayList<>()).add(0, order);
        return order;
    }

    public List<Order> getOrdersByLoginName(String loginName) {
        return new ArrayList<>(ordersByUser.getOrDefault(loginName, Collections.emptyList()));
    }
}
