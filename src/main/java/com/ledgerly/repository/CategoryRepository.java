    package com.ledgerly.repository;
    import org.springframework.data.jpa.repository.JpaRepository;
    import com.ledgerly.model.Category;

    public interface CategoryRepository extends JpaRepository<Category, Long> {
        
    }
