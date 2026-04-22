package com.restaurant.it210session13bai4.repository;

import com.restaurant.it210session13bai4.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {

        Session session = sessionFactory.getCurrentSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        return session.createQuery(hql, Medicine.class)
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}


//-----------------------------------------------------------------------
//| Tiêu chí          | HQL                      | Native SQL           |
//-----------------------------------------------------------------------
//| Làm việc với      | Object (Entity)          | Table (DB)           |
//| Viết theo         | Java class (Medicine)    | Tên bảng (medicines) |
//| Phụ thuộc DB      | Ít phụ thuộc             | Phụ thuộc mạnh       |
//| Đổi tên cột DB    | Không ảnh hưởng          | Toang                |
//-----------------------------------------------------------------------

//Vì sao HQL an toàn hơn?
//Không phụ thuộc tên bảng/cột
//Dùng entity → dễ refactor
//Hỗ trợ :param → chống SQL Injection