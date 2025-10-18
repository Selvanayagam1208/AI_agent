# Selenium Automation Framework

This is a Python-based test automation framework using Selenium WebDriver and pytest.

## Project Structure

```
├── config/              # Configuration files
│   ├── config.py       # Configuration management
│   └── .env.example    # Example environment variables
├── src/                # Source code
│   ├── pages/          # Page Object Models
│   ├── tests/          # Test cases
│   ├── utils/          # Utilities and helpers
│   └── conftest.py     # pytest fixtures
└── requirements.txt    # Project dependencies
```

## Setup

1. Create a virtual environment:
```bash
python -m venv venv
source venv/bin/activate  # On Windows: .\venv\Scripts\activate
```

2. Install dependencies:
```bash
pip install -r requirements.txt
```

3. Configure environment variables:
```bash
cp config/.env.example config/.env
# Edit config/.env with your settings
```

## Running Tests

To run all tests:
```bash
pytest src/tests
```

To run tests with HTML report:
```bash
pytest src/tests --html=report.html
```

## Writing Tests

1. Create page objects in `src/pages/`
2. Write test cases in `src/tests/`
3. Use fixtures from `conftest.py`

## Best Practices

1. Use Page Object Model
2. Keep tests independent
3. Use explicit waits
4. Maintain clean and documented code
5. Follow Python coding standards