package dairyfarm;

import java.util.*;
import java.time.LocalDate;

public class FarmManager {
    private List<Cattle> cattleList;
    private List<MilkRecord> milkRecords;
    private int nextCattleId = 1;

    public FarmManager() {
        cattleList = new ArrayList<>();
        milkRecords = new ArrayList<>();
    }

    // Cattle management
    public void addCattle(String name, String breed, int age) {
        Cattle cattle = new Cattle(nextCattleId++, name, breed, age);
        cattleList.add(cattle);
    }

    public List<Cattle> getAllCattle() {
        return cattleList;
    }

    public Cattle getCattleById(int id) {
        for (Cattle c : cattleList) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public boolean updateCattle(int id, String name, String breed, int age) {
        Cattle c = getCattleById(id);
        if (c != null) {
            c.setName(name);
            c.setBreed(breed);
            c.setAge(age);
            return true;
        }
        return false;
    }

    public boolean deleteCattle(int id) {
        Cattle c = getCattleById(id);
        if (c != null) {
            cattleList.remove(c);
            // Optionally remove related milk records
            milkRecords.removeIf(r -> r.getCattleId() == id);
            return true;
        }
        return false;
    }

    // Milk record management
    public void addMilkRecord(int cattleId, LocalDate date, double quantity) {
        milkRecords.add(new MilkRecord(cattleId, date, quantity));
    }

    public List<MilkRecord> getMilkRecordsByCattleId(int cattleId) {
        List<MilkRecord> result = new ArrayList<>();
        for (MilkRecord r : milkRecords) {
            if (r.getCattleId() == cattleId) result.add(r);
        }
        return result;
    }

    public List<MilkRecord> getAllMilkRecords() {
        return milkRecords;
    }
} 