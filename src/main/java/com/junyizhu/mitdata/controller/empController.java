package com.junyizhu.mitdata.controller;


import com.junyizhu.mitdata.batch.ChunkExecutor;
import com.junyizhu.mitdata.batch.ItemProcessor;
import com.junyizhu.mitdata.batch.ItemReader;
import com.junyizhu.mitdata.batch.ItemWriter;
import com.junyizhu.mitdata.domain.dto.EmployeesDto;
import com.junyizhu.mitdata.domain.request.PageRequest;
import com.junyizhu.mitdata.domain.vo.empVo;
import com.junyizhu.mitdata.service.EmpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RequestMapping("/emps")
@RestController
@RequiredArgsConstructor
public class empController {


    private final EmpService service;

    @GetMapping("/list")
    public List<empVo> listAll(@Valid @ModelAttribute PageRequest request) {

        return service.listAll(request);

    }

//    @GetMapping(value = "/stream", produces = "text/event-stream")
//    public SseEmitter stream(PageRequest pageRequest) {
//
//        SseEmitter emitter = new SseEmitter(60_000L);
//
//        CompletableFuture.runAsync(() -> {
//            try {
//                List<empVo> empVos = service.listAll(pageRequest);
//
//                Iterator<empVo> iterator = empVos.iterator();
//
//                ItemReader<empVo> reader = () -> iterator.hasNext() ? iterator.next() : null;
//
//
//                ItemProcessor<empVo, EmployeesDto> processor = emp -> {
//
//                    //1.获取员工编码转换为 String
//                    String empNo = emp.empNo().toString();
//
//                    //2.拼接fistName 和 lastName
//                    String empName = emp.firstName() + " " + emp.lastName();
//                    //3.将 M 转换成男， F转换成女
//                    String gender = emp.gender().getValue();
//
//                    LocalDate localDate = emp.birthDate();
//                    LocalDate hireDate = emp.hireDate();
//                    //4.创建 EmployeeDTO 并返回
//                    return new EmployeesDto(empNo, empName, gender, localDate, hireDate);
//
//                };
//
//                ItemWriter<empVo> writer = (items -> {emitter
//                        .send(SseEmitter
//                                .event().name("empVo")
//                                .data(items)); Thread.sleep(500);});
//
//                ChunkExecutor empVoChunkExecutor = new ChunkExecutor(100);
//
//                empVoChunkExecutor.execute(reader,processor, writer);
//
//                emitter.send(
//                        SseEmitter.event()
//                                .name("done")
//                                .data("查询完成")
//                );
//
//                emitter.complete();
//            } catch (Exception e) {
//                if (e instanceof InterruptedException) {
//                    Thread.currentThread().interrupt();
//                }
//
//                emitter.completeWithError(e);
//            }
//        });
//
//        return emitter;
//    }
}
