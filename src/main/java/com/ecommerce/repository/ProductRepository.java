package com.ecommerce.repository;

import com.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // this is optional bcz implementing jpaRepository will add this automatically
public interface ProductRepository extends JpaRepository<Product,Long> {

    Page<Product> findByActiveTrue(Pageable pageable);

}


/*
JpaRepository already gives you:

save()

findById()

findAll()

deleteById()

Pagination support

Sorting support
 */

