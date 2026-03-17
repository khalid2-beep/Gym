package database;

import model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public boolean insertMember(Member member) {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String sql = "INSERT INTO member (name, age, fee) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, member.getName());
            statement.setInt(2, member.getAge());
            statement.setDouble(3, member.getFee());

            int rows = statement.executeUpdate();

            statement.close();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }

    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();

        try {
            String sql = "SELECT * FROM member";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("member_id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double fee = resultSet.getDouble("fee");

                members.add(new Member(id, name, age, fee));
            }

            resultSet.close();
            statement.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return members;
    }

    public Member getMemberById(int memberId) {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String sql = "SELECT * FROM member WHERE member_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1,memberId);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double fee = resultSet.getDouble("fee");
                resultSet.close();
                statement.close();
                return new Member(memberId,name,age,fee);






            }
        }catch(SQLException e){
            e.printStackTrace();

        }finally {
            DatabaseConnection.closeConnection(connection);
        }
        return null;
    }

    public boolean updateMember(Member member) {
        Connection connection = DatabaseConnection.getConnection();
        try{
            String sql = "update member set name=?, age=?, fee=? where member_id=?";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1,member.getName());
            statement.setInt(2,member.getAge());
            statement.setDouble(3,member.getFee());
            statement.setInt(4,member.getId());

            int rows = statement.executeUpdate();
            statement.close();
            return rows > 0;


        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }finally {
            DatabaseConnection.closeConnection(connection);

        }


    }

    public boolean deleteMember(int memberId) {
        Connection connection = DatabaseConnection.getConnection();

        try {
            String sql = "DELETE FROM member WHERE member_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, memberId);

            int rows = statement.executeUpdate();

            statement.close();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }

    public List<Member> searchByName(String name) {
        List<Member> members = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();

        try {
            String sql = "SELECT * FROM member WHERE name ILIKE ? ORDER BY name";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, "%" + name + "%");

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("member_id");
                String memberName = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double fee = resultSet.getDouble("fee");

                members.add(new Member(id, memberName, age, fee));
            }

            resultSet.close();
            statement.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return members;
    }

    public List<Member> searchByFeeRange(double minFee, double maxFee) {
        List<Member> members = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();

        try {
            String sql = "SELECT * FROM member WHERE fee BETWEEN ? AND ? ORDER BY fee DESC";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setDouble(1, minFee);
            statement.setDouble(2, maxFee);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("member_id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double fee = resultSet.getDouble("fee");

                members.add(new Member(id, name, age, fee));
            }

            resultSet.close();
            statement.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return members;
    }

    public List<Member> searchByMinFee(double minFee) {
        List<Member> members = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();

        try {
            String sql = "SELECT * FROM member WHERE fee >= ? ORDER BY fee DESC";
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setDouble(1, minFee);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("member_id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double fee = resultSet.getDouble("fee");

                members.add(new Member(id, name, age, fee));
            }

            resultSet.close();
            statement.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

        return members;
    }
}