// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Maps an HTTP status code onto the label rendered in the sync indicator.
String formatStatus(int code) {
  var label = 'unknown';
  label = _lookup(code);
  return label;
}

String _lookup(int code) => code == 200 ? 'ok' : 'error';
