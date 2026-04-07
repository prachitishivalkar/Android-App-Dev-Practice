package com.example.exp11;

import android.os.Bundle;

import android.view.LayoutInflater;

import android.view.View;

import android.view.ViewGroup;

import android.widget.AdapterView;

import android.widget.BaseAdapter;

import android.widget.GridView;

import android.widget.ImageView;

import android.widget.ListView;

import android.widget.TextView;

import android.widget.Toast;

import androidx.activity.EdgeToEdge;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;

import androidx.core.view.ViewCompat;

import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v,
                                                                            insets) -> {

            Insets systemBars =

                    insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(systemBars.left, systemBars.top, systemBars.right,

                    systemBars.bottom);

            return insets;

        });

// 1. GridView Setup (Library Catalog)

        GridView gridView = findViewById(R.id.grid_view);

        List<Book> books = new ArrayList<>();

        books.add(new Book("The Great Gatsby",
                android.R.drawable.ic_menu_agenda));

        books.add(new Book("1984", android.R.drawable.ic_menu_camera));

        books.add(new Book("To Kill a Mockingbird",
                android.R.drawable.ic_menu_compass));

        books.add(new Book("Moby Dick", android.R.drawable.ic_menu_day));

        books.add(new Book("Pride and Prejudice",
                android.R.drawable.ic_menu_gallery));

        books.add(new Book("War and Peace", android.R.drawable.ic_menu_help));

        books.add(new Book("The Hobbit",
                android.R.drawable.ic_menu_info_details));

        books.add(new Book("Ulysses", android.R.drawable.ic_menu_mapmode));

        BookAdapter bookAdapter = new BookAdapter(books);

        gridView.setAdapter(bookAdapter);

// 5. GridView item click listener

        gridView.setOnItemClickListener((parent, view, position, id) -> {

            Book book = books.get(position);

            Toast.makeText(MainActivity.this, "Selected Book: " + book.title,

                    Toast.LENGTH_SHORT).show();

        });

// 2. ListView Setup (Recent Borrowers)

        ListView listView = findViewById(R.id.list_view);

        List<Borrower> borrowers = new ArrayList<>();

        borrowers.add(new Borrower("John Doe", "2023-10-01"));

        borrowers.add(new Borrower("Jane Smith", "2023-10-05"));

        borrowers.add(new Borrower("Alice Johnson", "2023-10-10"));

        borrowers.add(new Borrower("Bob Brown", "2023-10-12"));

        borrowers.add(new Borrower("Charlie Davis", "2023-10-15"));

        borrowers.add(new Borrower("Diana Prince", "2023-10-18"));

        BorrowerAdapter borrowerAdapter = new BorrowerAdapter(borrowers);

        listView.setAdapter(borrowerAdapter);

// 6. Add click listeners to ListView items

        listView.setOnItemClickListener((parent, view, position, id) -> {

            Borrower borrower = borrowers.get(position);

            String message = "Borrower: " + borrower.name + "\nCheck-in: " +

                    borrower.checkInDate;

            Toast.makeText(MainActivity.this, message,

                    Toast.LENGTH_SHORT).show();

        });

    }

// Model Classes

    static class Book {

        String title;

        int imageResId;

        Book(String title, int imageResId) {

            this.title = title;

            this.imageResId = imageResId;

        }

    }

    static class Borrower {

        String name;

        String checkInDate;

        Borrower(String name, String checkInDate) {

            this.name = name;

            this.checkInDate = checkInDate;

        }

    }

// Custom Adapter for GridView

    class BookAdapter extends BaseAdapter {

        private final List<Book> books;

        public BookAdapter(List<Book> books) {

            this.books = books;

        }

        @Override

        public int getCount() {

            return books.size();

        }

        @Override

        public Object getItem(int position) {

            return books.get(position);

        }

        @Override

        public long getItemId(int position) {

            return position;

        }

        @Override

        public View getView(int position, View convertView, ViewGroup parent) {

            if (convertView == null) {

                convertView =

                        LayoutInflater.from(parent.getContext()).inflate(R.layout.grid_item, parent,
                                false);

            }

            ImageView imageView = convertView.findViewById(R.id.book_image);

            TextView textView = convertView.findViewById(R.id.book_title);

            Book book = books.get(position);

            imageView.setImageResource(book.imageResId);

            textView.setText(book.title);

            return convertView;

        }

    }

// Custom Adapter for ListView

    class BorrowerAdapter extends BaseAdapter {

        private final List<Borrower> borrowers;

        public BorrowerAdapter(List<Borrower> borrowers) {

            this.borrowers = borrowers;

        }

        @Override

        public int getCount() {

            return borrowers.size();

        }

        @Override

        public Object getItem(int position) {

            return borrowers.get(position);

        }

        @Override

        public long getItemId(int position) {

            return position;

        }

        @Override

        public View getView(int position, View convertView, ViewGroup parent) {

            if (convertView == null) {

                convertView =

                        LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent,
                                false);

            }

            TextView nameView = convertView.findViewById(R.id.borrower_name);

            TextView dateView = convertView.findViewById(R.id.check_in_date);

            Borrower borrower = borrowers.get(position);

            nameView.setText(borrower.name);

            dateView.setText(borrower.checkInDate);

            return convertView;

        }

    }

}