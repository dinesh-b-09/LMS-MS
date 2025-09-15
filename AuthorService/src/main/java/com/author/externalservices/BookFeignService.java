package com.author.externalservices;

import com.author.dto.BookResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


import java.util.List;

@FeignClient(name = "BookService")
public interface BookFeignService
{
    @GetMapping("/book/getBooks/{email}")
    List<BookResponse> getBooksByAuthor(@PathVariable String email);
}
