package dikki_dev.learn_spring_aspect_oriented_programming.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

// "@Aspect" Annotation ini berasal dari AspectJ Dependency
@Aspect // Membuat "Aspect" dengan menambahkan @Aspect Annotation di Bean atau Component
@Component
@Slf4j
public class LogAspect {

    /*
        -- Join Point --
        - Di dalam Aspect, kita bisa menentukan Join Point (semacam rules)
        - Contohnya kita ingin mengeksekusi sesuatu untuk "SEMUA METHOD YANG ADA DI HelloService"
        - Atau mengeksekusi sesuatu untuk "SEMUA METHOD PUBLIC YANG ADA DI HelloService"
        - Atau mengeksekusi sesuatu untuk "SEMUA METHOD PUBLIC YANG ADA DI PACKAGE TERTENTU"
        - Intinya semua ini berhubungan untuk eksekusi lintas METHOD dan OBJECT


        -- Point Cut --
        - Kita wajib menambahkan "@Pointcut("expression") untuk menambahkan rules yang ada
        - Kita wajib membuat function "void" untuk memberikan nama nya

        -- Point Cut Expression --
        1. execution        : Eksekusi Method
        2. within           : Object sesuai yang ditentukan
        3. this             : Bean Reference adalah instance tipe yang diitentukan
        4. target           : Object adalah instance dari tipe yang ditentukan
        5. args             : Argument method adalah instance dari tipe yang ditentukan (misalnya method dengan argument string dan integer)

        6. @target          : Object yang memiliki annotation yang ditentukan
        7. @args            : Method apapun yang memiliki arguments nya memiliki annotation yang telah ditentukan
        8. @within          : Method di object yang memiliki annotation yang ditentukan
        9. @annotation      : Method yang memiliki annotation yang ditentukan
        10. bean            : Object dengan nama bean sesuai yang ditentukan
     */


     /*
        -- Advice --
        - Aksi yang akan dilakukan setelah semua rules tercapai
        1. Before           : Aspect akan menjalankan sebelum Join Point terjadi
        2. AfterReturning   : Aspect akan menjalankan aksi setelah Join Point return secara normal
        3. AfterThrowing    : Aspect akan menjalankan aksi setelah Join Point THROW EXCEPTION
        4. After            : Aspect akan menjalankan aksi setelah Join Point (mau itu Normal atau Exception)
        5. Around           : Aspect memiliki kesempatan untuk menjalankan aksi sebelum dan juga setelah
     */

    // Artinya kita akan membuat rules, mengeksekusi sesuatu di mana targetnya adalah semua method yang ada di "HelloService" Class
    // Class tersebut juga harus merupakan Bean / Component
    @Pointcut("target(dikki_dev.learn_spring_aspect_oriented_programming.service.HelloService)")
    public void helloServiceMethod(){} // Membuat nama "Pointcut"

    @Before("helloServiceMethod()") // Sebutkan nama "Pointcut" yang sudah di buat sebelumnya
    public void beforeHelloServiceMethod(JoinPoint joinPoint){
        log.info("Before HelloService Method"); // Akan print log sebelum semua method di "HelloService" di eksekusi

        String className = joinPoint.getTarget().getClass().getName(); // Mengambil full package location Class dari JoinPoint params
        String methodName = joinPoint.getSignature().getName(); // Mengambil methodName dari JoinPoint params
        log.info("Call from Advice {}.{}()", className, methodName);
    }

    /*
        -- Point Expression Format --
        *Bisa menggunakan Regex (beberapa contoh ada di bawah)

        a. Non Execution
        - within(com.xyz.service.*)                                             : Semua method di Bean package "service"
        - within(com.xyz.service..*)                                            : Semua method di Bean package "service" dan sub-package nya
        - target(com.xyz.service.ClassName)                                     : Semua method di Bean ClassName
        - args(java.lang.String, java.lang.String)                              : Semua method di Bean yang memiliki 2 Parameter String
        - @target(org.springframework.transaction.annotation.Transactional)     : Semua method yang memiliki '@Transactional' Annotation
        - bean(traceService)                                                    : Semua method di Bean dengan nama traceService
        - bean(*Service)                                                        : Semua method di Bean dengan akhiran Service


        b. Execution
        - Format khusus: execution(modifier-pattern type-pattern.method-pattern(param-pattern) throws-pattern)
        - execution(public **(..))                                              : Semua method di Bean yang public
        - execution(* set*(..))                                                 : Semua method dengan prefix set
        - execution(* com.xyz.service.AccountService.*(..))                     : Semua method di class AccountService
        - execution(* com.xyz.service.*.*(..))                                  : Semua method di package "service"
        - execution(* com.xyz.service..*.*(..))                                 : Semua method di package "service" dan sub-package nya

     */

    // Membuat PointCut dengan kondisi mengambil semua function yang ada di package tersebut dengan params(String) 1x saja tidak peduli "public" atau "private"
    @Pointcut("execution(* dikki_dev.learn_spring_aspect_oriented_programming.service.HelloService.*(java.lang.String))")
    public void pointCutHelloServiceWithStringParam(){}

    @Before("pointCutHelloServiceWithStringParam()")
    public void logStringParameter(JoinPoint joinPoint){
        String value = (String) joinPoint.getArgs()[0]; // Mengambil params String pertama yang digunakan saat method dipanggil
        log.info("Execute method with parameter: {}", value);
    }


    // -- Multiple Point Cut (menggabungkan banyak Pointcut ke dalam 1 Pointcut) --
    // Membuat Pointcut khusus untuk "service" package
    @Pointcut("execution(* dikki_dev.learn_spring_aspect_oriented_programming.service.*.*(..))")
    public void pointCutServicePackage(){}

    // Membuat Pointcut khusus untuk Bean yang akhirannya "Service"
    @Pointcut("bean(*Service)")
    public void pointCutServiceBean(){}

    // Membuat Pointcut khusus untuk public method
    @Pointcut("execution(public * *(..))")
    public void pointCutPublicMethod(){}

    // Menggabungkan semua pointCut dengan tanda "&&"
    @Pointcut("pointCutServicePackage() && pointCutServiceBean() && pointCutPublicMethod()")
    public void pointCutForPublicMethodOnServicePackage(){}

    @Before("pointCutForPublicMethodOnServicePackage()")
    public void logAllForPublicMethodOnServicePackage(){
        log.info("Log for All public service method on 'service' package");
    }

    // -- Passing Parameter with "args(value)" from Advice --
    // Menggunakan "args(value)" atau bisa "args(value1, value2)" jika lebih dari 1 params
    // Jadi tanpa menggunakan "JoinPoint" lagi dan bisa langsung mengambil params yang dikirimkan
    @Before("pointCutHelloServiceWithStringParam() && args(name)")
    public void logStringParameterWithPassingParamsFromAdvice(String name){
        log.info("Execute method with parameter (args from Advice): {}", name);
    }
}
