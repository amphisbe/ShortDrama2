package com.example.mvvm.sql;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.smartdigimkt.o1.b;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH'J!\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000f\"\u00020\u0004H'¢\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000f\"\u00020\u0004H'¢\u0006\u0002\u0010\u0010J!\u0010\u0012\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000f\"\u00020\u0004H'¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004H'¨\u0006\u0015"}, d2 = {"Lcom/example/mvvm/sql/UserDao;", "", "getAll", "", "Lcom/example/mvvm/sql/User;", "loadAllByIds", "userIds", "", "findByName", "first", "", "last", "insertAll", "", "users", "", "([Lcom/example/mvvm/sql/User;)V", "insertUsers", "updateUsers", b.z0, "user", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UserDao {
    @Delete
    void delete(@NotNull User user);

    @Query("SELECT * FROM user WHERE first_name LIKE :first AND last_name LIKE :last LIMIT 1")
    @NotNull
    User findByName(@NotNull String first, @NotNull String last);

    @Query("SELECT * FROM user")
    @NotNull
    List<User> getAll();

    @Insert
    void insertAll(@NotNull User... users);

    @Insert(onConflict = 1)
    void insertUsers(@NotNull User... users);

    @Query("SELECT * FROM user WHERE uid IN (:userIds)")
    @NotNull
    List<User> loadAllByIds(@NotNull int[] userIds);

    @Update
    void updateUsers(@NotNull User... users);
}
