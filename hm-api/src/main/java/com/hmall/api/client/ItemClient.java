package com.hmall.api.client;


import com.hmall.api.dto.ItemDTO;
import com.hmall.api.dto.OrderDetailDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;

@FeignClient("item-service")
public interface ItemClient {
    @GetMapping("/items")
    List<ItemDTO> queryItemByIds(@RequestParam("ids") Collection<Long> ids);

    @PutMapping("/items/stock/deduct")
    void deductStock(@RequestBody List<OrderDetailDTO> items);

/*    @GetMapping("/page")
    PageDTO<ItemDTO> queryItemByPage(PageQuery query);

    @GetMapping("{id}")
    ItemDTO queryItemById(@PathVariable("id") Long id);

    @PostMapping
    void saveItem(@RequestBody ItemDTO item);

    @PutMapping("/status/{id}/{status}")
    void updateItemStatus(@PathVariable("id") Long id, @PathVariable("status") Integer status);
    @PutMapping
    void updateItem(@RequestBody ItemDTO item);

    @DeleteMapping("{id}")
    void deleteItemById(@PathVariable("id") Long id);

    @PutMapping("/stock/deduct")
    void deductStock(@RequestBody List<OrderDetailDTO> items);*/



}

