package tw.nekomimi.nekogram.settings;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.BuildVars;
import org.telegram.messenger.R;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.Cells.TextSettingsCell;

import tw.nekomimi.nekogram.DatacenterActivity;

public class NekoAboutActivity extends BaseNekoSettingsActivity {

    private int identityRow;
    private int baseRow;
    private int themeRow;
    private int sourceCodeRow;
    private int licenseRow;
    private int datacenterStatusRow;

    @Override
    protected void updateRows() {
        super.updateRows();

        identityRow = addRow();
        baseRow = addRow();
        themeRow = addRow();
        sourceCodeRow = addRow();
        licenseRow = addRow();
        datacenterStatusRow = addRow();
    }

    @Override
    protected String getActionBarTitle() {
        return getString(R.string.About);
    }

    @Override
    protected void onItemClick(View view, int position, float x, float y) {
        if (position == sourceCodeRow || position == baseRow) {
            Browser.openUrl(getParentActivity(), "https://github.com/risin42/NagramX");
        } else if (position == licenseRow) {
            Browser.openUrl(getParentActivity(), "https://github.com/risin42/NagramX/blob/1254/LICENSE");
        } else if (position == datacenterStatusRow) {
            presentFragment(new DatacenterActivity(0));
        }
    }

    @Override
    protected BaseListAdapter createAdapter(Context context) {
        return new ListAdapter(context);
    }

    private class ListAdapter extends BaseListAdapter {

        public ListAdapter(Context context) {
            super(context);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, boolean partial) {
            if (holder.getItemViewType() == TYPE_SETTINGS) {
                TextSettingsCell textCell = (TextSettingsCell) holder.itemView;
                if (position == identityRow) {
                    textCell.setTextAndValue(getString(R.string.NagramX), getString(R.string.KrossGramAboutIdentityValue), false);
                } else if (position == baseRow) {
                    textCell.setTextAndValue(getString(R.string.KrossGramBasedOn), "NagramX " + BuildVars.BUILD_VERSION_STRING, true);
                } else if (position == themeRow) {
                    textCell.setTextAndValue(getString(R.string.KrossGramTheme), "AMOLED · #FF7A00", false);
                } else if (position == sourceCodeRow) {
                    textCell.setTextAndValue(getString(R.string.KrossGramSourceCode), "GitHub", true);
                } else if (position == licenseRow) {
                    textCell.setTextAndValue(getString(R.string.KrossGramLicense), "GPL-3.0", true);
                } else if (position == datacenterStatusRow) {
                    textCell.setText(getString(R.string.DatacenterStatus), false);
                }
            }
        }

        @Override
        public int getItemViewType(int position) {
            return TYPE_SETTINGS;
        }
    }
}
