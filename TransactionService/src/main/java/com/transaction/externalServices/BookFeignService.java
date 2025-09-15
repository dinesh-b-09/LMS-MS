package com.transaction.externalServices;

import com.transaction.dto.BookResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "BookService")
public interface BookFeignService
{
    @GetMapping("/book/getBookNameAndAuthorName/{bookId}")
    BookResponse getBookNameAndAuthorName(@PathVariable int bookId);
}
