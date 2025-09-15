package com.transaction.externalServices;

import com.transaction.dto.LibraryCardResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "LibraryCardService")
public interface LibraryCardFeignService
{
    @GetMapping("/libraryCard/getStudentEmailAndCardNo/{email}")
    LibraryCardResponse getStudentEmailAndCardNo(@PathVariable String email);

}
