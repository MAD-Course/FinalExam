

public class Registration extends AppCompatActivity {

    private EditText etId;
    private EditText etName;
    private EditText etGender;
    private EditText etPassword;
    private EditText etCity;
    private EditText etCountry;
    private Button btnSubmit;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        rgGender = findViewById(R.id.rgGender);
        btnSubmit = findViewById(R.id.btnSubmit);


        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String id = etId.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String gender = etGender.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String country = etCountry.getText().toString().trim();
                String city = etCity.getText().toString().trim();

                
                if (name.isEmpty()) {
                    etName.setError("Name cannot be empty");
                    etName.requestFocus();
                    return;
                }


                if (password.isEmpty()) {
                    etPassword.setError("Password cannot be empty");
                    etPassword.requestFocus();
                    return;
                }


            }
        });
    }
    public PatientAdapter(Context context, List<Users> patientList) {
        this.context     = context;
        this.patientList = patientList;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.registration, parent, false);
        return new PatientViewHolder(view);
    }
}