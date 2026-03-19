package com.yx198.helloserver.controller;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public String getUser(@PathVariable Long id) {
        return "查询成功，ID: " + id;
    }

    @PostMapping
    public String createUser(@RequestBody User user) {
        return "新增成功：" + user.getName();
    }

    @PutMapping("/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody User user) {
        return "更新成功，ID: " + id + "，新名字: " + user.getName();
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return "删除成功，ID: " + id;
    }
}