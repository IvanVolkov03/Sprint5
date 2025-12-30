import static org.junit.jupiter.api.Assertions.*;

import model.FragileParcel;
import model.Parcel;
import model.PerishableParcel;
import model.StandardParcel;
import org.junit.jupiter.api.Test;
import services.ParcelBox;

class ParcelTest {

    @Test
    void testStandardParcelCost1() {
        StandardParcel p = new StandardParcel("Книги", 10, "Москва", 1);
        assertEquals(20, p.calculateDeliveryCost(), "Стоимость посылки неверна");
    }

    @Test
    void testFragileParcelCost() {
        // Хрупкая посылка (обычно дороже)
        FragileParcel p = new FragileParcel("Ваза", 2, "Псков", 2);
        assertEquals(8, p.calculateDeliveryCost(), "Стоимость посылки неверна");
    }

    @Test
    void testPerishableParcelCost() {
        // Хрупкая посылка (обычно дороже)
        PerishableParcel p = new PerishableParcel("Стол", 30, "Тула", 4, 8);
        assertEquals(90, p.calculateDeliveryCost(), "Стоимость посылки неверна");
    }

    @Test
    void testIsExpired() {
        // Создаем посылку: отправлена в 1 день, срок хранения 5 дней (до 6-го дня включительно)
        PerishableParcel p = new PerishableParcel("Молоко", 1, "Адрес", 1, 5);

        // Сценарий 1: Еще не испортилась (день 3)
        assertFalse(p.isExpired(3));

        // Сценарий 2: Граничное значение (день 6 — последний день)
        assertFalse(p.isExpired(6));

        // Сценарий 3: Испортилась (день 7)
        assertTrue(p.isExpired(7));
    }

    @Test
    void testAddParcelStandard() {
        // Стандартный сценарий 1: Добавление одной посылки в пустую коробку
        ParcelBox<StandardParcel> box = new ParcelBox<>(50);
        StandardParcel p1 = new StandardParcel("Книги", 10, "Москва", 1);

        box.addParcel(p1);

        assertEquals(1, box.getAllParcels().size(), "Количество посылок должно быть 1");
        assertEquals(10, box.getCurrentWeight(), "Текущий вес должен быть 10");
    }

    @Test
    void testAddMultipleParcels() {
        // Стандартный сценарий 2: Добавление нескольких разных посылок
        ParcelBox<Parcel> box = new ParcelBox<>(100);
        StandardParcel p1 = new StandardParcel("Одежда", 20, "Казань", 1);
        FragileParcel p2 = new FragileParcel("Зеркало", 5, "Сочи", 2);

        box.addParcel(p1);
        box.addParcel(p2);

        assertEquals(2, box.getAllParcels().size());
        assertEquals(25, box.getCurrentWeight());
        assertTrue(box.getAllParcels().contains(p1));
        assertTrue(box.getAllParcels().contains(p2));
    }

    @Test
    void testAddParcelBoundaryLimit() {
        // Граничный сценарий: Вес посылки в точности равен свободному месту в коробке
        ParcelBox<StandardParcel> box = new ParcelBox<>(15);
        StandardParcel p1 = new StandardParcel("Гантель", 15, "Омск", 1);

        box.addParcel(p1);

        assertEquals(1, box.getAllParcels().size(), "Посылка весом ровно с лимит должна добавиться");
        assertEquals(15, box.getCurrentWeight());
    }

    @Test
    void testAddParcelExceedWeight() {
        // Сценарий превышения веса: Попытка добавить посылку тяжелее лимита
        ParcelBox<StandardParcel> box = new ParcelBox<>(20);
        StandardParcel p1 = new StandardParcel("Ноутбук", 5, "СПб", 1);
        StandardParcel p2 = new StandardParcel("Холодильник", 30, "СПб", 2); // Слишком тяжелая

        box.addParcel(p1); // Пройдет (5 кг)
        box.addParcel(p2); // Не должно пройти (5 + 30 > 20)

        assertEquals(1, box.getAllParcels().size(), "В коробке должна остаться только первая посылка");
        assertEquals(5, box.getCurrentWeight(), "Вес не должен измениться после неудачного добавления");
        assertFalse(box.getAllParcels().contains(p2), "Вторая посылка не должна присутствовать в списке");
    }
}