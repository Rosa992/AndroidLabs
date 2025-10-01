public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_NAME = 1;
    private static final String PREFS_NAME = "MyPrefs";
    private static final String KEY_EDITTEXT = "editTextValue";

    private EditText editText;
    private Button nextButton;

    // Load saved value from SharedPreferences
    SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
    String savedValue = prefs.getString(KEY_EDITTEXT, null);
        if (savedValue != null) {
        editText.setText(savedValue);
    }

    // Launch NameActivity when Next button is clicked
        nextButton.setOnClickListener(v -> {
        String value = editText.getText().toString();
        Intent intent = new Intent(MainActivity.this, NameActivity.class);
        intent.putExtra("editTextValue", value);
        startActivityForResult(intent, REQUEST_CODE_NAME);
    });
}
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_name);

        welcomeTextView = findViewById(R.id.welcomeTextView);
        dontCallMeButton = findViewById(R.id.dontCallMeButton);
        thankYouButton = findViewById(R.id.thankYouButton);

        // (a) Get the user’s name passed from MainActivity
        String userName = getIntent().getStringExtra("editTextValue");
        if (userName != null && !userName.trim().isEmpty()) {
            welcomeTextView.setText("Welcome " + userName + "!");
        } else {
            welcomeTextView.setText("Welcome!");
        }

        // (b) Don’t call me that → setResult(0) and finish
        dontCallMeButton.setOnClickListener(v -> {
            setResult(0); // RESULT_CANCELED would also work
            finish();
        });

        // (c) Thank you → setResult(1) and finish
        thankYouButton.setOnClickListener(v -> {
            setResult(1); // custom "success" result code
            finish();
        });
    }
}
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        nextButton = findViewById(R.id.nextButton);

        // (c) Load saved value from SharedPreferences (if it exists)
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedValue = prefs.getString(KEY_EDITTEXT, null); // null = not saved yet
        if (savedValue != null) {
            editText.setText(savedValue);
        }

        // (a) On Next button click → launch NameActivity with data
        nextButton.setOnClickListener(v -> {
            String value = editText.getText().toString();

            Intent intent = new Intent(MainActivity.this, NameActivity.class);
            intent.putExtra("editTextValue", value);

            startActivityForResult(intent, REQUEST_CODE_NAME);
        });
    }

    // Handle result from NameActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_NAME && resultCode == RESULT_OK && data != null) {
            String returnValue = data.getStringExtra("returnValue");
            Toast.makeText(this, "Returned: " + returnValue, Toast.LENGTH_SHORT).show();
        }
    }

    // (b) Override onPause to save EditText value into SharedPreferences
    @Override
    protected void onPause() {
        super.onPause();

        String currentValue = editText.getText().toString();
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_EDITTEXT, currentValue);
        editor.apply();
    }
}
