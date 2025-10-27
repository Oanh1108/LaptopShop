package com.website.laptop_shop.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.website.laptop_shop.entities.HangSanXuat;
import com.website.laptop_shop.service.HangSanXuatService;

@RestController
@RequestMapping("/api/HangSanXuats")
public class HangSXApi {
    @Autowired
    HangSanXuatService hangSanXuatService;

    @GetMapping
    public List<HangSanXuat> getHangSanXuats(){
        return hangSanXuatService.getHangSanXuats();
    }

    @GetMapping("/{id}")
    HangSanXuat getHangSanXuat(@PathVariable Long id){
        return hangSanXuatService.getHangSanXuat(id);
    }

    @PostMapping()
    HangSanXuat createHangSanXuat(@RequestBody HangSanXuat hangSanXuat){
        return  hangSanXuatService.createHangSanXuat(hangSanXuat);
    }

    @PutMapping("/{id}")
    HangSanXuat updateHangSanXuat(@PathVariable Long id, @RequestBody HangSanXuat hangSanXuat){
        hangSanXuat.setId(id);
        return hangSanXuatService.updateHangSanXuat(hangSanXuat);
    }

    @DeleteMapping("/{id}")
    String deleteHangSanXuat(@PathVariable Long id){
        return  hangSanXuatService.deleteHangSanXuat(id);
    }

    @GetMapping("/search")
    public List<HangSanXuat> searchHangSanXuatByName(@RequestParam("name") String name) {
        return hangSanXuatService.searchHangSanXuatByName(name);  
    }
}
