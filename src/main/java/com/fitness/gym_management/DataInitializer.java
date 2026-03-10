package com.fitness.gym_management;

import com.fitness.gym_management.model.FitnessClass;
import com.fitness.gym_management.model.Member;
import com.fitness.gym_management.repository.FitnessClassRepository;
import com.fitness.gym_management.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepo;
    private final FitnessClassRepository classRepo;

    public DataInitializer(MemberRepository memberRepo,
                           FitnessClassRepository classRepo) {
        this.memberRepo = memberRepo;
        this.classRepo = classRepo;
    }

    @Override
    public void run(String... args) {
        // ───────────── Membri ─────────────
        if (memberRepo.count() == 0) {
            System.out.println("📊 Adaug membri inițiali...");

            Member member1 = new Member();
            member1.setName("Ana Maria");
            member1.setUsername("ana");
            member1.setEmail("ana@gymflow.ro");
            member1.setPassword("ana123"); // În producție: BCrypt!
            memberRepo.save(member1);

            Member member2 = new Member();
            member2.setName("Ion Popescu");
            member2.setUsername("ion");
            member2.setEmail("ion@gymflow.ro");
            member2.setPassword("ion123");
            memberRepo.save(member2);

            Member member3 = new Member();
            member3.setName("Maria Ionescu");
            member3.setUsername("maria");
            member3.setEmail("maria@gymflow.ro");
            member3.setPassword("maria123");
            memberRepo.save(member3);

            System.out.println("✅ Membri adăugați: " + memberRepo.count());
            System.out.println("👤 Login: ana / ana123");
            System.out.println("👤 Login: ion / ion123");
            System.out.println("👤 Login: maria / maria123");
        }

        // ───────────── Clase de fitness ─────────────
        if (classRepo.count() == 0) {
            System.out.println("📊 Adaug clase de fitness inițiale...");

            FitnessClass yoga = new FitnessClass();
            yoga.setTitle("Yoga");
            yoga.setTrainer("Ana Ionescu");
            yoga.setRoom("Sala 1");
            yoga.setDescription("Yoga pentru relaxare");
            classRepo.save(yoga);

            FitnessClass pilates = new FitnessClass();
            pilates.setTitle("Pilates");
            pilates.setTrainer("Maria Popescu");
            pilates.setRoom("Sala 2");
            pilates.setDescription("Pilates nivel mediu");
            classRepo.save(pilates);

            FitnessClass zumba = new FitnessClass();
            zumba.setTitle("Zumba");
            zumba.setTrainer("Elena Diaconu");
            zumba.setRoom("Sala 3");
            zumba.setDescription("Dans și fitness");
            classRepo.save(zumba);

            FitnessClass spinning = new FitnessClass();
            spinning.setTitle("Spinning");
            spinning.setTrainer("Andrei Popescu");
            spinning.setRoom("Sala 4");
            spinning.setDescription("Cardio intensiv");
            classRepo.save(spinning);

            System.out.println("✅ Clase adăugate: " + classRepo.count());
        }

        System.out.println("🚀 Aplicația este gata de folosit!");
    }
}