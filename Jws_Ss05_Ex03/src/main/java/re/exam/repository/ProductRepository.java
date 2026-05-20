package re.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.exam.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
