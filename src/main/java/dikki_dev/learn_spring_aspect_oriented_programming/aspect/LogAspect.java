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
    public void helloServiceMethod(){ // Nama Method adalah nama "Pointcut" nya, saat menggunakan Advice, kita wajib menyebutkan nama methodnya
    }

    @Before("helloServiceMethod()") // Sebutkan nama "Pointcut" yang sudah di buat sebelumnya
    public void beforeHelloServiceMethod(JoinPoint joinPoint){
        log.info("Before HelloService Method"); // Akan print log sebelum semua method di "HelloService" di eksekusi

        String className = joinPoint.getTarget().getClass().getName(); // Mengambil full package location Class dari JoinPoint params
        String methodName = joinPoint.getSignature().getName(); // Mengambil methodName dari JoinPoint params
        log.info("Call from Advice {}.{}()", className, methodName);
    }
}
